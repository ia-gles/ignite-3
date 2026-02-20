Инструкция для debian
Debian GNU/Linux 13 (trixie)

Устанавливаем
openjdk-21-jdk
IntelliJ IDEA 2025.2.6.1 (Community Edition)
openjdk 25.0.2 2026-01-20
gradle 9.3.1

В .bashrc нужно добавить:

export JAVA_HOME=/usr/lib/jvm/java-25-openjdk-amd64
export IGNITE_HOME=${MYHOME}/Apache-Ignite/ignite3-db-3.1.0-custom
export IGNITE_CLI_HOME=${MYHOME}/Apache-Ignite/ignite3-cli-3.1.0-custom
export IGNITE_SOURCES=${MYHOME}/Apache-Ignite/apache-ignite-3.1.0-src
export GRADLE_HOME=/opt/gradle/gradle-9.3.1

Также, нужно модифицировать PATH, чтобы запускались gradle 9.3.1 и java 25 

Скачиваем исходники Apache Ignite 3 с оф. сайта:
https://ignite.apache.org/download.cgi#source

Распаковываем, открываем в IDEA как проект, т.е. выбираем build.gradle
Выбираем openjdk 21 (да!), меняем в gradle.properties строку
projectVersion = 3.1.0 на
projectVersion = 3.1.0-custom (или что-нибудь свое),
собираем проект в zip архив командой в панели gradle (в IDEA gradle 8.6):

gradle clean distZip

Добавляем код вставок FFM API (в репозитории уже есть) в файлы:

~/apache-ignite-3.1.0-src/modules/runner/src/main/java/org/apache/ignite/internal/app/IgniteRunner.java - Отвечает за запуск Ignite
~/apache-ignite-3.1.0-src/modules/sql-engine/src/main/java/org/apache/ignite/internal/sql/engine/exec/fsm/QueryExecutor.java - исполнитель запросов SQL

В терминале, в корне проекта даем команду:

gradlew clean distZip

После чего, если повезет, будут собраны zip архивы с сервером и клиентом:

${MYPATH}/apache-ignite-3.1.0-src/packaging/db/build/distributions/ignite3-db-3.1.0-custom.zip
${MYPATH}/apache-ignite-3.1.0-src/packaging/cli/build/distributions/ignite3-cli-3.1.0-custom.zip

В директории ${IGNITE_SOURCES}/cpp приложен код минимальной библиотеки С++.
Код компилируеся и собирается командами:

g++ -std=c++20 -c library.cpp TestFFMClassIface.cpp -fPIC
gcc -shared -o libffm.so library.o TestFFMClassIface.o

Компилятор g++ (Debian 14.2.0-19) 14.2.0

Полученную библиотеку libffm.so кладем в папку с ignite:
${MYHOME}/Apache-Ignite/ignite3-db-3.1.0-custom/lib

Из директории ${MYHOME}/Apache-Ignite/ignite3-db-3.1.0-custom запускаем ignite3db:
./bin/ignite3db start

Из директории ${MYHOME}/Apache-Ignite/ignite3-cli-3.1.0-custom запускаем клиента cli:
./bin/ignite3
Подключаемся, создаем кластер.
Командой sql переходим в режим sql.
После чего можно создать таблицу (см. README.md):

CREATE TABLE IF NOT EXISTS Person (id int primary key,  city varchar,  name varchar,  age int,  company varchar);

В терминале ignite3db появится вывод из библиотеки libffm.so.




