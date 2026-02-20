/*
 * Licensed to the Apache Software Foundation (ASF) under one or more
 * contributor license agreements. See the NOTICE file distributed with
 * this work for additional information regarding copyright ownership.
 * The ASF licenses this file to You under the Apache License, Version 2.0
 * (the "License"); you may not use this file except in compliance with
 * the License. You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.apache.ignite.internal.app;

/// FFM API
import static java.lang.foreign.ValueLayout.ADDRESS;
import static java.lang.foreign.ValueLayout.JAVA_LONG;

import java.lang.foreign.Arena;
import java.lang.foreign.FunctionDescriptor;
import java.lang.foreign.Linker;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.SymbolLookup;
import java.lang.invoke.MethodHandle;
import java.nio.charset.StandardCharsets;
/// FFM API

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import jdk.internal.misc.Signal;
import jdk.internal.misc.Signal.Handler;
import org.apache.ignite.IgniteServer;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

/**
 * The main entry point for running new Ignite node. Command-line arguments can be provided using environment variables
 * {@code IGNITE_CONFIG_PATH}, {@code IGNITE_WORK_DIR} and {@code IGNITE_NODE_NAME} for {@code --config-path}, {@code --work-dir} and
 * {@code --node-name} command line arguments respectively.
 */
@Command(name = "runner")
public class IgniteRunner implements Callable<IgniteServer> {
    @Option(names = "--config-path", description = "Path to node configuration file in HOCON format.", required = true)
    private Path configPath;

    @Option(names = "--work-dir", description = "Path to node working directory.", required = true)
    private Path workDir;

    @Option(names = "--node-name", description = "Node name.", required = true)
    private String nodeName;

    @Override
    public IgniteServer call() throws Exception {
        return IgniteServer.start(nodeName, configPath.toAbsolutePath(), workDir);
    }

    /**
     * Starts a new Ignite node.
     *
     * @param args CLI args to start a new node.
     * @return New Ignite node.
     */
    public static IgniteServer start(String... args) {

        /// FFM API
        SymbolLookup stdlib = Linker.nativeLinker().defaultLookup();
        MethodHandle strlen = Linker.nativeLinker().downcallHandle(
                stdlib.find("strlen").orElseThrow(),
                FunctionDescriptor.of(JAVA_LONG, ADDRESS));

        try (Arena offHeap = Arena.ofConfined()) {
            // This line allocates a region of off-heap memory to store the string "Java 21 rocks! Yay!!!". The
            // MemorySegment object represents the allocated off-heap memory.
            MemorySegment str = offHeap.allocateFrom("Java 25 with Foreign Function and Memory API RUNS!", StandardCharsets.UTF_8);
            // This line calls the strlen() function to calculate the length of the string "Java 21 works". The strlen()
            // function takes a pointer to a string as input and returns the length of the string as output.
            long len = (long) strlen.invoke(str);
            System.out.println("LENGTH = " + len);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        /// FFM API

        CommandLine commandLine = new CommandLine(new IgniteRunner());
        commandLine.setDefaultValueProvider(new EnvironmentDefaultValueProvider());
        int exitCode = commandLine.execute(args);
        if (exitCode != 0) {
            System.exit(exitCode);
        }
        return commandLine.getExecutionResult();
    }

    /**
     * Main method for running a new Ignite node.
     *
     * @param args CLI args to start a new node.
     */
    public static void main(String[] args) {
        IgniteServer server = start(args);
        AtomicBoolean shutdown = new AtomicBoolean(false);

        Handler handler = sig -> {
            try {
                System.out.println("Ignite node shutting down...");
                shutdown.set(true);
                server.shutdown();
            } catch (Throwable t) {
                System.out.println("Failed to shutdown: " + t.getMessage());

                t.printStackTrace(System.out);
            }

            // Copy-paste from default JVM signal handler java.lang.Terminator#setup.
            System.exit(sig.getNumber() + 0200);
        };

        Signal.handle(new Signal("INT"), handler);
        Signal.handle(new Signal("TERM"), handler);

        try {
            server.waitForInitAsync().get();
        } catch (ExecutionException | InterruptedException e) {
            if (!shutdown.get()) {
                System.out.println("Error when starting the node: " + e.getMessage());

                e.printStackTrace(System.out);

                System.exit(1);
            }
        }
    }
}
