package org.apache.ignite.internal.sql.engine.rule.logical;

import com.google.common.base.MoreObjects;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.Var;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import javax.annotation.CheckReturnValue;
import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;
import javax.annotation.concurrent.Immutable;
import javax.annotation.concurrent.NotThreadSafe;
import org.apache.calcite.plan.RelRule;
import org.apache.calcite.rel.rules.PushProjector;
import org.apache.calcite.tools.RelBuilderFactory;
import org.immutables.value.Generated;

/**
 * {@code ImmutableIgniteProjectCorrelateTransposeRule} contains immutable implementation classes generated from
 * abstract value types defined as nested inside {@link IgniteProjectCorrelateTransposeRule}.
 * @see ImmutableIgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig
 */
@Generated(from = "IgniteProjectCorrelateTransposeRule", generator = "Immutables")
@SuppressWarnings({"all"})
@ParametersAreNonnullByDefault
@javax.annotation.processing.Generated("org.immutables.processor.ProxyProcessor")
final class ImmutableIgniteProjectCorrelateTransposeRule {
  private ImmutableIgniteProjectCorrelateTransposeRule() {}

  /**
   * Immutable implementation of {@link IgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig}.
   * <p>
   * Use the builder to create immutable instances:
   * {@code ImmutableIgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig.builder()}.
   */
  @Generated(from = "IgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig", generator = "Immutables")
  @Immutable
  @CheckReturnValue
  static final class IgniteProjectCorrelateTransposeRuleConfig
      implements IgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig {
    private final RelBuilderFactory relBuilderFactory;
    private final @Nullable @org.checkerframework.checker.nullness.qual.Nullable String description;
    private final RelRule.OperandTransform operandSupplier;
    private final PushProjector.ExprCondition preserveExprCondition;

    private IgniteProjectCorrelateTransposeRuleConfig(ImmutableIgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig.Builder builder) {
      this.description = builder.description;
      this.preserveExprCondition = builder.preserveExprCondition;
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

    private IgniteProjectCorrelateTransposeRuleConfig(
        RelBuilderFactory relBuilderFactory,
        @Nullable @org.checkerframework.checker.nullness.qual.Nullable String description,
        RelRule.OperandTransform operandSupplier,
        PushProjector.ExprCondition preserveExprCondition) {
      this.relBuilderFactory = relBuilderFactory;
      this.description = description;
      this.operandSupplier = operandSupplier;
      this.preserveExprCondition = preserveExprCondition;
      this.initShim = null;
    }

    private static final byte STAGE_INITIALIZING = -1;
    private static final byte STAGE_UNINITIALIZED = 0;
    private static final byte STAGE_INITIALIZED = 1;
    @SuppressWarnings("Immutable")
    private transient volatile InitShim initShim = new InitShim();

    @Generated(from = "IgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig", generator = "Immutables")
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
        return "Cannot build IgniteProjectCorrelateTransposeRuleConfig, attribute initializers form cycle " + attributes;
      }
    }

    private RelBuilderFactory relBuilderFactoryInitialize() {
      return IgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig.super.relBuilderFactory();
    }

    private RelRule.OperandTransform operandSupplierInitialize() {
      return IgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig.super.operandSupplier();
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
     * @return The value of the {@code preserveExprCondition} attribute
     */
    @Override
    public PushProjector.ExprCondition preserveExprCondition() {
      return preserveExprCondition;
    }

    /**
     * Copy the current immutable object by setting a value for the {@link IgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig#relBuilderFactory() relBuilderFactory} attribute.
     * A shallow reference equality check is used to prevent copying of the same value by returning {@code this}.
     * @param value A new value for relBuilderFactory
     * @return A modified copy or the {@code this} object
     */
    public final ImmutableIgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig withRelBuilderFactory(RelBuilderFactory value) {
      if (this.relBuilderFactory == value) return this;
      RelBuilderFactory newValue = Objects.requireNonNull(value, "relBuilderFactory");
      return new ImmutableIgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig(newValue, this.description, this.operandSupplier, this.preserveExprCondition);
    }

    /**
     * Copy the current immutable object by setting a value for the {@link IgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig#description() description} attribute.
     * An equals check used to prevent copying of the same value by returning {@code this}.
     * @param value A new value for description (can be {@code null})
     * @return A modified copy or the {@code this} object
     */
    public final ImmutableIgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig withDescription(@Nullable @org.checkerframework.checker.nullness.qual.Nullable String value) {
      if (Objects.equals(this.description, value)) return this;
      return new ImmutableIgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig(this.relBuilderFactory, value, this.operandSupplier, this.preserveExprCondition);
    }

    /**
     * Copy the current immutable object by setting a value for the {@link IgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig#operandSupplier() operandSupplier} attribute.
     * A shallow reference equality check is used to prevent copying of the same value by returning {@code this}.
     * @param value A new value for operandSupplier
     * @return A modified copy or the {@code this} object
     */
    public final ImmutableIgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig withOperandSupplier(RelRule.OperandTransform value) {
      if (this.operandSupplier == value) return this;
      RelRule.OperandTransform newValue = Objects.requireNonNull(value, "operandSupplier");
      return new ImmutableIgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig(this.relBuilderFactory, this.description, newValue, this.preserveExprCondition);
    }

    /**
     * Copy the current immutable object by setting a value for the {@link IgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig#preserveExprCondition() preserveExprCondition} attribute.
     * A shallow reference equality check is used to prevent copying of the same value by returning {@code this}.
     * @param value A new value for preserveExprCondition
     * @return A modified copy or the {@code this} object
     */
    public final ImmutableIgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig withPreserveExprCondition(PushProjector.ExprCondition value) {
      if (this.preserveExprCondition == value) return this;
      PushProjector.ExprCondition newValue = Objects.requireNonNull(value, "preserveExprCondition");
      return new ImmutableIgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig(this.relBuilderFactory, this.description, this.operandSupplier, newValue);
    }

    /**
     * This instance is equal to all instances of {@code IgniteProjectCorrelateTransposeRuleConfig} that have equal attribute values.
     * @return {@code true} if {@code this} is equal to {@code another} instance
     */
    @Override
    public boolean equals(@Nullable Object another) {
      if (this == another) return true;
      return another instanceof ImmutableIgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig
          && equalsByValue((ImmutableIgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig) another);
    }

    private boolean equalsByValue(ImmutableIgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig another) {
      return relBuilderFactory.equals(another.relBuilderFactory)
          && Objects.equals(description, another.description)
          && operandSupplier.equals(another.operandSupplier)
          && preserveExprCondition.equals(another.preserveExprCondition);
    }

    /**
     * Computes a hash code from attributes: {@code relBuilderFactory}, {@code description}, {@code operandSupplier}, {@code preserveExprCondition}.
     * @return hashCode value
     */
    @Override
    public int hashCode() {
      @Var int h = 5381;
      h += (h << 5) + relBuilderFactory.hashCode();
      h += (h << 5) + Objects.hashCode(description);
      h += (h << 5) + operandSupplier.hashCode();
      h += (h << 5) + preserveExprCondition.hashCode();
      return h;
    }

    /**
     * Prints the immutable value {@code IgniteProjectCorrelateTransposeRuleConfig} with attribute values.
     * @return A string representation of the value
     */
    @Override
    public String toString() {
      return MoreObjects.toStringHelper("IgniteProjectCorrelateTransposeRuleConfig")
          .omitNullValues()
          .add("relBuilderFactory", relBuilderFactory)
          .add("description", description)
          .add("operandSupplier", operandSupplier)
          .add("preserveExprCondition", preserveExprCondition)
          .toString();
    }

    /**
     * Creates an immutable copy of a {@link IgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig} value.
     * Uses accessors to get values to initialize the new immutable instance.
     * If an instance is already immutable, it is returned as is.
     * @param instance The instance to copy
     * @return A copied immutable IgniteProjectCorrelateTransposeRuleConfig instance
     */
    public static ImmutableIgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig copyOf(IgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig instance) {
      if (instance instanceof ImmutableIgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig) {
        return (ImmutableIgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig) instance;
      }
      return ImmutableIgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig.builder()
          .from(instance)
          .build();
    }

    /**
     * Creates a builder for {@link ImmutableIgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig IgniteProjectCorrelateTransposeRuleConfig}.
     * <pre>
     * ImmutableIgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig.builder()
     *    .withRelBuilderFactory(org.apache.calcite.tools.RelBuilderFactory) // optional {@link IgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig#relBuilderFactory() relBuilderFactory}
     *    .withDescription(String | null) // nullable {@link IgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig#description() description}
     *    .withOperandSupplier(org.apache.calcite.plan.RelRule.OperandTransform) // optional {@link IgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig#operandSupplier() operandSupplier}
     *    .withPreserveExprCondition(org.apache.calcite.rel.rules.PushProjector.ExprCondition) // required {@link IgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig#preserveExprCondition() preserveExprCondition}
     *    .build();
     * </pre>
     * @return A new IgniteProjectCorrelateTransposeRuleConfig builder
     */
    public static ImmutableIgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig.Builder builder() {
      return new ImmutableIgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig.Builder();
    }

    /**
     * Builds instances of type {@link ImmutableIgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig IgniteProjectCorrelateTransposeRuleConfig}.
     * Initialize attributes and then invoke the {@link #build()} method to create an
     * immutable instance.
     * <p><em>{@code Builder} is not thread-safe and generally should not be stored in a field or collection,
     * but instead used immediately to create instances.</em>
     */
    @Generated(from = "IgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig", generator = "Immutables")
    @NotThreadSafe
    public static final class Builder {
      private static final long INIT_BIT_PRESERVE_EXPR_CONDITION = 0x1L;
      private long initBits = 0x1L;

      private @Nullable RelBuilderFactory relBuilderFactory;
      private @Nullable @org.checkerframework.checker.nullness.qual.Nullable String description;
      private @Nullable RelRule.OperandTransform operandSupplier;
      private @Nullable PushProjector.ExprCondition preserveExprCondition;

      private Builder() {
      }

      /**
       * Fill a builder with attribute values from the provided {@code org.apache.ignite.internal.sql.engine.rule.logical.IgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig} instance.
       * @param instance The instance from which to copy values
       * @return {@code this} builder for use in a chained invocation
       */
      @CanIgnoreReturnValue 
      public final Builder from(IgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig instance) {
        Objects.requireNonNull(instance, "instance");
        mergeInternal(instance);
        return this;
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

      private void mergeInternal(Object object) {
        @Var long bits = 0;
        if (object instanceof IgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig) {
          IgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig instance = (IgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig) object;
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
          this.withPreserveExprCondition(instance.preserveExprCondition());
        }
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
      }

      /**
       * Initializes the value for the {@link IgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig#relBuilderFactory() relBuilderFactory} attribute.
       * <p><em>If not set, this attribute will have a default value as returned by the initializer of {@link IgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig#relBuilderFactory() relBuilderFactory}.</em>
       * @param relBuilderFactory The value for relBuilderFactory 
       * @return {@code this} builder for use in a chained invocation
       */
      @CanIgnoreReturnValue 
      public final Builder withRelBuilderFactory(RelBuilderFactory relBuilderFactory) {
        this.relBuilderFactory = Objects.requireNonNull(relBuilderFactory, "relBuilderFactory");
        return this;
      }

      /**
       * Initializes the value for the {@link IgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig#description() description} attribute.
       * @param description The value for description (can be {@code null})
       * @return {@code this} builder for use in a chained invocation
       */
      @CanIgnoreReturnValue 
      public final Builder withDescription(@Nullable @org.checkerframework.checker.nullness.qual.Nullable String description) {
        this.description = description;
        return this;
      }

      /**
       * Initializes the value for the {@link IgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig#operandSupplier() operandSupplier} attribute.
       * <p><em>If not set, this attribute will have a default value as returned by the initializer of {@link IgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig#operandSupplier() operandSupplier}.</em>
       * @param operandSupplier The value for operandSupplier 
       * @return {@code this} builder for use in a chained invocation
       */
      @CanIgnoreReturnValue 
      public final Builder withOperandSupplier(RelRule.OperandTransform operandSupplier) {
        this.operandSupplier = Objects.requireNonNull(operandSupplier, "operandSupplier");
        return this;
      }

      /**
       * Initializes the value for the {@link IgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig#preserveExprCondition() preserveExprCondition} attribute.
       * @param preserveExprCondition The value for preserveExprCondition 
       * @return {@code this} builder for use in a chained invocation
       */
      @CanIgnoreReturnValue 
      public final Builder withPreserveExprCondition(PushProjector.ExprCondition preserveExprCondition) {
        this.preserveExprCondition = Objects.requireNonNull(preserveExprCondition, "preserveExprCondition");
        initBits &= ~INIT_BIT_PRESERVE_EXPR_CONDITION;
        return this;
      }

      /**
       * Builds a new {@link ImmutableIgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig IgniteProjectCorrelateTransposeRuleConfig}.
       * @return An immutable instance of IgniteProjectCorrelateTransposeRuleConfig
       * @throws java.lang.IllegalStateException if any required attributes are missing
       */
      public ImmutableIgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig build() {
        if (initBits != 0) {
          throw new IllegalStateException(formatRequiredAttributesMessage());
        }
        return new ImmutableIgniteProjectCorrelateTransposeRule.IgniteProjectCorrelateTransposeRuleConfig(this);
      }

      private String formatRequiredAttributesMessage() {
        List<String> attributes = new ArrayList<>();
        if ((initBits & INIT_BIT_PRESERVE_EXPR_CONDITION) != 0) attributes.add("preserveExprCondition");
        return "Cannot build IgniteProjectCorrelateTransposeRuleConfig, some of required attributes are not set " + attributes;
      }
    }
  }
}
