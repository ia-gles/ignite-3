package org.apache.ignite.internal.sql.engine.rule.logical;

import com.google.common.base.MoreObjects;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.Var;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import javax.annotation.CheckReturnValue;
import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;
import javax.annotation.concurrent.Immutable;
import javax.annotation.concurrent.NotThreadSafe;
import org.apache.calcite.plan.RelOptRule;
import org.apache.calcite.plan.RelRule;
import org.apache.calcite.tools.RelBuilderFactory;
import org.immutables.value.Generated;

/**
 * {@code ImmutableLogicalOrToUnionRule} contains immutable implementation classes generated from
 * abstract value types defined as nested inside {@link LogicalOrToUnionRule}.
 * @see ImmutableLogicalOrToUnionRule.Config
 */
@Generated(from = "LogicalOrToUnionRule", generator = "Immutables")
@SuppressWarnings({"all"})
@ParametersAreNonnullByDefault
@javax.annotation.processing.Generated("org.immutables.processor.ProxyProcessor")
final class ImmutableLogicalOrToUnionRule {
  private ImmutableLogicalOrToUnionRule() {}

  /**
   * Immutable implementation of {@link LogicalOrToUnionRule.Config}.
   * <p>
   * Use the builder to create immutable instances:
   * {@code ImmutableLogicalOrToUnionRule.Config.builder()}.
   */
  @Generated(from = "LogicalOrToUnionRule.Config", generator = "Immutables")
  @Immutable
  @CheckReturnValue
  static final class Config
      implements LogicalOrToUnionRule.Config {
    private final RelBuilderFactory relBuilderFactory;
    private final @Nullable @org.checkerframework.checker.nullness.qual.Nullable String description;
    private final RelRule.OperandTransform operandSupplier;
    private final Function<LogicalOrToUnionRule.Config, RelOptRule> ruleFactory;

    private Config(ImmutableLogicalOrToUnionRule.Config.Builder builder) {
      this.description = builder.description;
      this.ruleFactory = builder.ruleFactory;
      if (builder.relBuilderFactory != null) {
        initShim.withRelBuilderFactory(builder.relBuilderFactory);
      }
      if (builder.operandSupplier != null) {
        initShim.withOperandSupplier(builder.operandSupplier);
      }
      //--before generateDerivedConstruction
      this.relBuilderFactory = initShim.relBuilderFactory();
      this.operandSupplier = initShim.operandSupplier();
      //--before generateAfterConstruction
      this.initShim = null;
      //--after these
    }

    private Config(
        RelBuilderFactory relBuilderFactory,
        @Nullable @org.checkerframework.checker.nullness.qual.Nullable String description,
        RelRule.OperandTransform operandSupplier,
        Function<LogicalOrToUnionRule.Config, RelOptRule> ruleFactory) {
      this.relBuilderFactory = relBuilderFactory;
      this.description = description;
      this.operandSupplier = operandSupplier;
      this.ruleFactory = ruleFactory;
      this.initShim = null;
    }

    private static final byte STAGE_INITIALIZING = -1;
    private static final byte STAGE_UNINITIALIZED = 0;
    private static final byte STAGE_INITIALIZED = 1;
    @SuppressWarnings("Immutable")
    private transient volatile InitShim initShim = new InitShim();

    @Generated(from = "LogicalOrToUnionRule.Config", generator = "Immutables")
    private final class InitShim {
      private byte relBuilderFactoryBuildStage = STAGE_UNINITIALIZED;
      private RelBuilderFactory relBuilderFactory;

      RelBuilderFactory relBuilderFactory() {
        if (relBuilderFactoryBuildStage == STAGE_INITIALIZING) throw new IllegalStateException(formatInitCycleMessage());
        if (relBuilderFactoryBuildStage == STAGE_UNINITIALIZED) {
          relBuilderFactoryBuildStage = STAGE_INITIALIZING;
          RelBuilderFactory computedValue = relBuilderFactoryInitialize();
          this.relBuilderFactory = Objects.requireNonNull(computedValue, "relBuilderFactory");
          relBuilderFactoryBuildStage = STAGE_INITIALIZED;
        }
        return this.relBuilderFactory;
      }

      void withRelBuilderFactory(RelBuilderFactory relBuilderFactory) {
        this.relBuilderFactory = relBuilderFactory;
        relBuilderFactoryBuildStage = STAGE_INITIALIZED;
      }

      private byte operandSupplierBuildStage = STAGE_UNINITIALIZED;
      private RelRule.OperandTransform operandSupplier;

      RelRule.OperandTransform operandSupplier() {
        if (operandSupplierBuildStage == STAGE_INITIALIZING) throw new IllegalStateException(formatInitCycleMessage());
        if (operandSupplierBuildStage == STAGE_UNINITIALIZED) {
          operandSupplierBuildStage = STAGE_INITIALIZING;
          RelRule.OperandTransform computedValue = operandSupplierInitialize();
          this.operandSupplier = Objects.requireNonNull(computedValue, "operandSupplier");
          operandSupplierBuildStage = STAGE_INITIALIZED;
        }
        return this.operandSupplier;
      }

      void withOperandSupplier(RelRule.OperandTransform operandSupplier) {
        this.operandSupplier = operandSupplier;
        operandSupplierBuildStage = STAGE_INITIALIZED;
      }

      private String formatInitCycleMessage() {
        List<String> attributes = new ArrayList<>();
        if (relBuilderFactoryBuildStage == STAGE_INITIALIZING) attributes.add("relBuilderFactory");
        if (operandSupplierBuildStage == STAGE_INITIALIZING) attributes.add("operandSupplier");
        return "Cannot build Config, attribute initializers form cycle " + attributes;
      }
    }

    private RelBuilderFactory relBuilderFactoryInitialize() {
      return LogicalOrToUnionRule.Config.super.relBuilderFactory();
    }

    private RelRule.OperandTransform operandSupplierInitialize() {
      return LogicalOrToUnionRule.Config.super.operandSupplier();
    }

    /**
     * @return The value of the {@code relBuilderFactory} attribute
     */
    @Override
    public RelBuilderFactory relBuilderFactory() {
      InitShim shim = this.initShim;
      return shim != null
          ? shim.relBuilderFactory()
          : this.relBuilderFactory;
    }

    /**
     * @return The value of the {@code description} attribute
     */
    @Override
    public @Nullable @org.checkerframework.checker.nullness.qual.Nullable String description() {
      return description;
    }

    /**
     * @return The value of the {@code operandSupplier} attribute
     */
    @Override
    public RelRule.OperandTransform operandSupplier() {
      InitShim shim = this.initShim;
      return shim != null
          ? shim.operandSupplier()
          : this.operandSupplier;
    }

    /**
     * @return The value of the {@code ruleFactory} attribute
     */
    @Override
    public Function<LogicalOrToUnionRule.Config, RelOptRule> ruleFactory() {
      return ruleFactory;
    }

    /**
     * Copy the current immutable object by setting a value for the {@link LogicalOrToUnionRule.Config#relBuilderFactory() relBuilderFactory} attribute.
     * A shallow reference equality check is used to prevent copying of the same value by returning {@code this}.
     * @param value A new value for relBuilderFactory
     * @return A modified copy or the {@code this} object
     */
    public final ImmutableLogicalOrToUnionRule.Config withRelBuilderFactory(RelBuilderFactory value) {
      if (this.relBuilderFactory == value) return this;
      RelBuilderFactory newValue = Objects.requireNonNull(value, "relBuilderFactory");
      return new ImmutableLogicalOrToUnionRule.Config(newValue, this.description, this.operandSupplier, this.ruleFactory);
    }

    /**
     * Copy the current immutable object by setting a value for the {@link LogicalOrToUnionRule.Config#description() description} attribute.
     * An equals check used to prevent copying of the same value by returning {@code this}.
     * @param value A new value for description (can be {@code null})
     * @return A modified copy or the {@code this} object
     */
    public final ImmutableLogicalOrToUnionRule.Config withDescription(@Nullable @org.checkerframework.checker.nullness.qual.Nullable String value) {
      if (Objects.equals(this.description, value)) return this;
      return new ImmutableLogicalOrToUnionRule.Config(this.relBuilderFactory, value, this.operandSupplier, this.ruleFactory);
    }

    /**
     * Copy the current immutable object by setting a value for the {@link LogicalOrToUnionRule.Config#operandSupplier() operandSupplier} attribute.
     * A shallow reference equality check is used to prevent copying of the same value by returning {@code this}.
     * @param value A new value for operandSupplier
     * @return A modified copy or the {@code this} object
     */
    public final ImmutableLogicalOrToUnionRule.Config withOperandSupplier(RelRule.OperandTransform value) {
      if (this.operandSupplier == value) return this;
      RelRule.OperandTransform newValue = Objects.requireNonNull(value, "operandSupplier");
      return new ImmutableLogicalOrToUnionRule.Config(this.relBuilderFactory, this.description, newValue, this.ruleFactory);
    }

    /**
     * Copy the current immutable object by setting a value for the {@link LogicalOrToUnionRule.Config#ruleFactory() ruleFactory} attribute.
     * A shallow reference equality check is used to prevent copying of the same value by returning {@code this}.
     * @param value A new value for ruleFactory
     * @return A modified copy or the {@code this} object
     */
    public final ImmutableLogicalOrToUnionRule.Config withRuleFactory(Function<LogicalOrToUnionRule.Config, RelOptRule> value) {
      if (this.ruleFactory == value) return this;
      Function<LogicalOrToUnionRule.Config, RelOptRule> newValue = Objects.requireNonNull(value, "ruleFactory");
      return new ImmutableLogicalOrToUnionRule.Config(this.relBuilderFactory, this.description, this.operandSupplier, newValue);
    }

    /**
     * This instance is equal to all instances of {@code Config} that have equal attribute values.
     * @return {@code true} if {@code this} is equal to {@code another} instance
     */
    @Override
    public boolean equals(@Nullable Object another) {
      if (this == another) return true;
      return another instanceof ImmutableLogicalOrToUnionRule.Config
          && equalsByValue((ImmutableLogicalOrToUnionRule.Config) another);
    }

    private boolean equalsByValue(ImmutableLogicalOrToUnionRule.Config another) {
      return relBuilderFactory.equals(another.relBuilderFactory)
          && Objects.equals(description, another.description)
          && operandSupplier.equals(another.operandSupplier)
          && ruleFactory.equals(another.ruleFactory);
    }

    /**
     * Computes a hash code from attributes: {@code relBuilderFactory}, {@code description}, {@code operandSupplier}, {@code ruleFactory}.
     * @return hashCode value
     */
    @Override
    public int hashCode() {
      @Var int h = 5381;
      h += (h << 5) + relBuilderFactory.hashCode();
      h += (h << 5) + Objects.hashCode(description);
      h += (h << 5) + operandSupplier.hashCode();
      h += (h << 5) + ruleFactory.hashCode();
      return h;
    }

    /**
     * Prints the immutable value {@code Config} with attribute values.
     * @return A string representation of the value
     */
    @Override
    public String toString() {
      return MoreObjects.toStringHelper("Config")
          .omitNullValues()
          .add("relBuilderFactory", relBuilderFactory)
          .add("description", description)
          .add("operandSupplier", operandSupplier)
          .add("ruleFactory", ruleFactory)
          .toString();
    }

    /**
     * Creates an immutable copy of a {@link LogicalOrToUnionRule.Config} value.
     * Uses accessors to get values to initialize the new immutable instance.
     * If an instance is already immutable, it is returned as is.
     * @param instance The instance to copy
     * @return A copied immutable Config instance
     */
    public static ImmutableLogicalOrToUnionRule.Config copyOf(LogicalOrToUnionRule.Config instance) {
      if (instance instanceof ImmutableLogicalOrToUnionRule.Config) {
        return (ImmutableLogicalOrToUnionRule.Config) instance;
      }
      return ImmutableLogicalOrToUnionRule.Config.builder()
          .from(instance)
          .build();
    }

    /**
     * Creates a builder for {@link ImmutableLogicalOrToUnionRule.Config Config}.
     * <pre>
     * ImmutableLogicalOrToUnionRule.Config.builder()
     *    .withRelBuilderFactory(org.apache.calcite.tools.RelBuilderFactory) // optional {@link LogicalOrToUnionRule.Config#relBuilderFactory() relBuilderFactory}
     *    .withDescription(String | null) // nullable {@link LogicalOrToUnionRule.Config#description() description}
     *    .withOperandSupplier(org.apache.calcite.plan.RelRule.OperandTransform) // optional {@link LogicalOrToUnionRule.Config#operandSupplier() operandSupplier}
     *    .withRuleFactory(function.Function&lt;org.apache.ignite.internal.sql.engine.rule.logical.LogicalOrToUnionRule.Config, org.apache.calcite.plan.RelOptRule&gt;) // required {@link LogicalOrToUnionRule.Config#ruleFactory() ruleFactory}
     *    .build();
     * </pre>
     * @return A new Config builder
     */
    public static ImmutableLogicalOrToUnionRule.Config.Builder builder() {
      return new ImmutableLogicalOrToUnionRule.Config.Builder();
    }

    /**
     * Builds instances of type {@link ImmutableLogicalOrToUnionRule.Config Config}.
     * Initialize attributes and then invoke the {@link #build()} method to create an
     * immutable instance.
     * <p><em>{@code Builder} is not thread-safe and generally should not be stored in a field or collection,
     * but instead used immediately to create instances.</em>
     */
    @Generated(from = "LogicalOrToUnionRule.Config", generator = "Immutables")
    @NotThreadSafe
    public static final class Builder {
      private static final long INIT_BIT_RULE_FACTORY = 0x1L;
      private long initBits = 0x1L;

      private @Nullable RelBuilderFactory relBuilderFactory;
      private @Nullable @org.checkerframework.checker.nullness.qual.Nullable String description;
      private @Nullable RelRule.OperandTransform operandSupplier;
      private @Nullable Function<LogicalOrToUnionRule.Config, RelOptRule> ruleFactory;

      private Builder() {
      }

      /**
       * Fill a builder with attribute values from the provided {@code org.apache.calcite.plan.RelRule.Config} instance.
       * @param instance The instance from which to copy values
       * @return {@code this} builder for use in a chained invocation
       */
      @CanIgnoreReturnValue 
      public final Builder from(RelRule.Config instance) {
        Objects.requireNonNull(instance, "instance");
        mergeInternal(instance);
        return this;
      }

      /**
       * Fill a builder with attribute values from the provided {@code org.apache.ignite.internal.sql.engine.rule.logical.LogicalOrToUnionRule.Config} instance.
       * @param instance The instance from which to copy values
       * @return {@code this} builder for use in a chained invocation
       */
      @CanIgnoreReturnValue 
      public final Builder from(LogicalOrToUnionRule.Config instance) {
        Objects.requireNonNull(instance, "instance");
        mergeInternal(instance);
        return this;
      }

      private void mergeInternal(Object object) {
        @Var long bits = 0;
        if (object instanceof RelRule.Config) {
          RelRule.Config instance = (RelRule.Config) object;
          if ((bits & 0x2L) == 0) {
            this.withRelBuilderFactory(instance.relBuilderFactory());
            bits |= 0x2L;
          }
          if ((bits & 0x1L) == 0) {
            @org.checkerframework.checker.nullness.qual.Nullable String descriptionValue = instance.description();
            if (descriptionValue != null) {
              withDescription(descriptionValue);
            }
            bits |= 0x1L;
          }
          if ((bits & 0x4L) == 0) {
            this.withOperandSupplier(instance.operandSupplier());
            bits |= 0x4L;
          }
        }
        if (object instanceof LogicalOrToUnionRule.Config) {
          LogicalOrToUnionRule.Config instance = (LogicalOrToUnionRule.Config) object;
          if ((bits & 0x1L) == 0) {
            @org.checkerframework.checker.nullness.qual.Nullable String descriptionValue = instance.description();
            if (descriptionValue != null) {
              withDescription(descriptionValue);
            }
            bits |= 0x1L;
          }
          if ((bits & 0x2L) == 0) {
            this.withRelBuilderFactory(instance.relBuilderFactory());
            bits |= 0x2L;
          }
          if ((bits & 0x4L) == 0) {
            this.withOperandSupplier(instance.operandSupplier());
            bits |= 0x4L;
          }
          this.withRuleFactory(instance.ruleFactory());
        }
      }

      /**
       * Initializes the value for the {@link LogicalOrToUnionRule.Config#relBuilderFactory() relBuilderFactory} attribute.
       * <p><em>If not set, this attribute will have a default value as returned by the initializer of {@link LogicalOrToUnionRule.Config#relBuilderFactory() relBuilderFactory}.</em>
       * @param relBuilderFactory The value for relBuilderFactory 
       * @return {@code this} builder for use in a chained invocation
       */
      @CanIgnoreReturnValue 
      public final Builder withRelBuilderFactory(RelBuilderFactory relBuilderFactory) {
        this.relBuilderFactory = Objects.requireNonNull(relBuilderFactory, "relBuilderFactory");
        return this;
      }

      /**
       * Initializes the value for the {@link LogicalOrToUnionRule.Config#description() description} attribute.
       * @param description The value for description (can be {@code null})
       * @return {@code this} builder for use in a chained invocation
       */
      @CanIgnoreReturnValue 
      public final Builder withDescription(@Nullable @org.checkerframework.checker.nullness.qual.Nullable String description) {
        this.description = description;
        return this;
      }

      /**
       * Initializes the value for the {@link LogicalOrToUnionRule.Config#operandSupplier() operandSupplier} attribute.
       * <p><em>If not set, this attribute will have a default value as returned by the initializer of {@link LogicalOrToUnionRule.Config#operandSupplier() operandSupplier}.</em>
       * @param operandSupplier The value for operandSupplier 
       * @return {@code this} builder for use in a chained invocation
       */
      @CanIgnoreReturnValue 
      public final Builder withOperandSupplier(RelRule.OperandTransform operandSupplier) {
        this.operandSupplier = Objects.requireNonNull(operandSupplier, "operandSupplier");
        return this;
      }

      /**
       * Initializes the value for the {@link LogicalOrToUnionRule.Config#ruleFactory() ruleFactory} attribute.
       * @param ruleFactory The value for ruleFactory 
       * @return {@code this} builder for use in a chained invocation
       */
      @CanIgnoreReturnValue 
      public final Builder withRuleFactory(Function<LogicalOrToUnionRule.Config, RelOptRule> ruleFactory) {
        this.ruleFactory = Objects.requireNonNull(ruleFactory, "ruleFactory");
        initBits &= ~INIT_BIT_RULE_FACTORY;
        return this;
      }

      /**
       * Builds a new {@link ImmutableLogicalOrToUnionRule.Config Config}.
       * @return An immutable instance of Config
       * @throws java.lang.IllegalStateException if any required attributes are missing
       */
      public ImmutableLogicalOrToUnionRule.Config build() {
        if (initBits != 0) {
          throw new IllegalStateException(formatRequiredAttributesMessage());
        }
        return new ImmutableLogicalOrToUnionRule.Config(this);
      }

      private String formatRequiredAttributesMessage() {
        List<String> attributes = new ArrayList<>();
        if ((initBits & INIT_BIT_RULE_FACTORY) != 0) attributes.add("ruleFactory");
        return "Cannot build Config, some of required attributes are not set " + attributes;
      }
    }
  }
}
