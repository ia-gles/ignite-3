package org.apache.ignite.internal.sql.engine.rule.logical;

import com.google.common.base.MoreObjects;
import com.google.common.primitives.Booleans;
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
import org.apache.calcite.rel.rules.FilterJoinRule;
import org.apache.calcite.tools.RelBuilderFactory;
import org.immutables.value.Generated;

/**
 * {@code ImmutableIgniteJoinConditionPushRule} contains immutable implementation classes generated from
 * abstract value types defined as nested inside {@link IgniteJoinConditionPushRule}.
 * @see ImmutableIgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig
 */
@Generated(from = "IgniteJoinConditionPushRule", generator = "Immutables")
@SuppressWarnings({"all"})
@ParametersAreNonnullByDefault
@javax.annotation.processing.Generated("org.immutables.processor.ProxyProcessor")
final class ImmutableIgniteJoinConditionPushRule {
  private ImmutableIgniteJoinConditionPushRule() {}

  /**
   * Immutable implementation of {@link IgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig}.
   * <p>
   * Use the builder to create immutable instances:
   * {@code ImmutableIgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig.builder()}.
   * Use the static factory method to create immutable instances:
   * {@code ImmutableIgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig.of()}.
   */
  @Generated(from = "IgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig", generator = "Immutables")
  @Immutable
  @CheckReturnValue
  static final class IgniteJoinConditionPushRuleConfig
      implements IgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig {
    private final RelBuilderFactory relBuilderFactory;
    private final @Nullable @org.checkerframework.checker.nullness.qual.Nullable String description;
    private final RelRule.OperandTransform operandSupplier;
    private final boolean smart;
    private final FilterJoinRule.Predicate predicate;

    private IgniteJoinConditionPushRuleConfig(FilterJoinRule.Predicate predicate) {
      this.predicate = Objects.requireNonNull(predicate, "predicate");
      this.description = null;
      this.relBuilderFactory = initShim.relBuilderFactory();
      this.operandSupplier = initShim.operandSupplier();
      this.smart = initShim.isSmart();
      this.initShim = null;
    }

    private IgniteJoinConditionPushRuleConfig(ImmutableIgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig.Builder builder) {
      this.description = builder.description;
      this.predicate = builder.predicate;
      if (builder.relBuilderFactory != null) {
        initShim.withRelBuilderFactory(builder.relBuilderFactory);
      }
      if (builder.operandSupplier != null) {
        initShim.withOperandSupplier(builder.operandSupplier);
      }
      if (builder.smartIsSet()) {
        initShim.withSmart(builder.smart);
      }
      //--before generateDerivedConstruction
      this.relBuilderFactory = initShim.relBuilderFactory();
      this.operandSupplier = initShim.operandSupplier();
      this.smart = initShim.isSmart();
      //--before generateAfterConstruction
      this.initShim = null;
      //--after these
    }

    private IgniteJoinConditionPushRuleConfig(
        RelBuilderFactory relBuilderFactory,
        @Nullable @org.checkerframework.checker.nullness.qual.Nullable String description,
        RelRule.OperandTransform operandSupplier,
        boolean smart,
        FilterJoinRule.Predicate predicate) {
      this.relBuilderFactory = relBuilderFactory;
      this.description = description;
      this.operandSupplier = operandSupplier;
      this.smart = smart;
      this.predicate = predicate;
      this.initShim = null;
    }

    private static final byte STAGE_INITIALIZING = -1;
    private static final byte STAGE_UNINITIALIZED = 0;
    private static final byte STAGE_INITIALIZED = 1;
    @SuppressWarnings("Immutable")
    private transient volatile InitShim initShim = new InitShim();

    @Generated(from = "IgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig", generator = "Immutables")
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

      private byte smartBuildStage = STAGE_UNINITIALIZED;
      private boolean smart;

      boolean isSmart() {
        if (smartBuildStage == STAGE_INITIALIZING) throw new IllegalStateException(formatInitCycleMessage());
        if (smartBuildStage == STAGE_UNINITIALIZED) {
          smartBuildStage = STAGE_INITIALIZING;
          boolean computedValue = isSmartInitialize();
          this.smart = computedValue;
          smartBuildStage = STAGE_INITIALIZED;
        }
        return this.smart;
      }

      void withSmart(boolean smart) {
        this.smart = smart;
        smartBuildStage = STAGE_INITIALIZED;
      }

      private String formatInitCycleMessage() {
        List<String> attributes = new ArrayList<>();
        if (relBuilderFactoryBuildStage == STAGE_INITIALIZING) attributes.add("relBuilderFactory");
        if (operandSupplierBuildStage == STAGE_INITIALIZING) attributes.add("operandSupplier");
        if (smartBuildStage == STAGE_INITIALIZING) attributes.add("smart");
        return "Cannot build IgniteJoinConditionPushRuleConfig, attribute initializers form cycle " + attributes;
      }
    }

    private RelBuilderFactory relBuilderFactoryInitialize() {
      return IgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig.super.relBuilderFactory();
    }

    private RelRule.OperandTransform operandSupplierInitialize() {
      return IgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig.super.operandSupplier();
    }

    private boolean isSmartInitialize() {
      return IgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig.super.isSmart();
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
     * @return The value of the {@code smart} attribute
     */
    @Override
    public boolean isSmart() {
      InitShim shim = this.initShim;
      return shim != null
          ? shim.isSmart()
          : this.smart;
    }

    /**
     * @return The value of the {@code predicate} attribute
     */
    @Override
    public FilterJoinRule.Predicate getPredicate() {
      return predicate;
    }

    /**
     * Copy the current immutable object by setting a value for the {@link IgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig#relBuilderFactory() relBuilderFactory} attribute.
     * A shallow reference equality check is used to prevent copying of the same value by returning {@code this}.
     * @param value A new value for relBuilderFactory
     * @return A modified copy or the {@code this} object
     */
    public final ImmutableIgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig withRelBuilderFactory(RelBuilderFactory value) {
      if (this.relBuilderFactory == value) return this;
      RelBuilderFactory newValue = Objects.requireNonNull(value, "relBuilderFactory");
      return new ImmutableIgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig(newValue, this.description, this.operandSupplier, this.smart, this.predicate);
    }

    /**
     * Copy the current immutable object by setting a value for the {@link IgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig#description() description} attribute.
     * An equals check used to prevent copying of the same value by returning {@code this}.
     * @param value A new value for description (can be {@code null})
     * @return A modified copy or the {@code this} object
     */
    public final ImmutableIgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig withDescription(@Nullable @org.checkerframework.checker.nullness.qual.Nullable String value) {
      if (Objects.equals(this.description, value)) return this;
      return new ImmutableIgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig(this.relBuilderFactory, value, this.operandSupplier, this.smart, this.predicate);
    }

    /**
     * Copy the current immutable object by setting a value for the {@link IgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig#operandSupplier() operandSupplier} attribute.
     * A shallow reference equality check is used to prevent copying of the same value by returning {@code this}.
     * @param value A new value for operandSupplier
     * @return A modified copy or the {@code this} object
     */
    public final ImmutableIgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig withOperandSupplier(RelRule.OperandTransform value) {
      if (this.operandSupplier == value) return this;
      RelRule.OperandTransform newValue = Objects.requireNonNull(value, "operandSupplier");
      return new ImmutableIgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig(this.relBuilderFactory, this.description, newValue, this.smart, this.predicate);
    }

    /**
     * Copy the current immutable object by setting a value for the {@link IgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig#isSmart() smart} attribute.
     * A value equality check is used to prevent copying of the same value by returning {@code this}.
     * @param value A new value for smart
     * @return A modified copy or the {@code this} object
     */
    public final ImmutableIgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig withSmart(boolean value) {
      if (this.smart == value) return this;
      return new ImmutableIgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig(this.relBuilderFactory, this.description, this.operandSupplier, value, this.predicate);
    }

    /**
     * Copy the current immutable object by setting a value for the {@link IgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig#getPredicate() predicate} attribute.
     * A shallow reference equality check is used to prevent copying of the same value by returning {@code this}.
     * @param value A new value for predicate
     * @return A modified copy or the {@code this} object
     */
    public final ImmutableIgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig withPredicate(FilterJoinRule.Predicate value) {
      if (this.predicate == value) return this;
      FilterJoinRule.Predicate newValue = Objects.requireNonNull(value, "predicate");
      return new ImmutableIgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig(this.relBuilderFactory, this.description, this.operandSupplier, this.smart, newValue);
    }

    /**
     * This instance is equal to all instances of {@code IgniteJoinConditionPushRuleConfig} that have equal attribute values.
     * @return {@code true} if {@code this} is equal to {@code another} instance
     */
    @Override
    public boolean equals(@Nullable Object another) {
      if (this == another) return true;
      return another instanceof ImmutableIgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig
          && equalsByValue((ImmutableIgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig) another);
    }

    private boolean equalsByValue(ImmutableIgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig another) {
      return relBuilderFactory.equals(another.relBuilderFactory)
          && Objects.equals(description, another.description)
          && operandSupplier.equals(another.operandSupplier)
          && smart == another.smart
          && predicate.equals(another.predicate);
    }

    /**
     * Computes a hash code from attributes: {@code relBuilderFactory}, {@code description}, {@code operandSupplier}, {@code smart}, {@code predicate}.
     * @return hashCode value
     */
    @Override
    public int hashCode() {
      @Var int h = 5381;
      h += (h << 5) + relBuilderFactory.hashCode();
      h += (h << 5) + Objects.hashCode(description);
      h += (h << 5) + operandSupplier.hashCode();
      h += (h << 5) + Booleans.hashCode(smart);
      h += (h << 5) + predicate.hashCode();
      return h;
    }

    /**
     * Prints the immutable value {@code IgniteJoinConditionPushRuleConfig} with attribute values.
     * @return A string representation of the value
     */
    @Override
    public String toString() {
      return MoreObjects.toStringHelper("IgniteJoinConditionPushRuleConfig")
          .omitNullValues()
          .add("relBuilderFactory", relBuilderFactory)
          .add("description", description)
          .add("operandSupplier", operandSupplier)
          .add("smart", smart)
          .add("predicate", predicate)
          .toString();
    }

    /**
     * Construct a new immutable {@code IgniteJoinConditionPushRuleConfig} instance.
     * @param predicate The value for the {@code predicate} attribute
     * @return An immutable IgniteJoinConditionPushRuleConfig instance
     */
    public static ImmutableIgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig of(FilterJoinRule.Predicate predicate) {
      return new ImmutableIgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig(predicate);
    }

    /**
     * Creates an immutable copy of a {@link IgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig} value.
     * Uses accessors to get values to initialize the new immutable instance.
     * If an instance is already immutable, it is returned as is.
     * @param instance The instance to copy
     * @return A copied immutable IgniteJoinConditionPushRuleConfig instance
     */
    public static ImmutableIgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig copyOf(IgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig instance) {
      if (instance instanceof ImmutableIgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig) {
        return (ImmutableIgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig) instance;
      }
      return ImmutableIgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig.builder()
          .from(instance)
          .build();
    }

    /**
     * Creates a builder for {@link ImmutableIgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig IgniteJoinConditionPushRuleConfig}.
     * <pre>
     * ImmutableIgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig.builder()
     *    .withRelBuilderFactory(org.apache.calcite.tools.RelBuilderFactory) // optional {@link IgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig#relBuilderFactory() relBuilderFactory}
     *    .withDescription(String | null) // nullable {@link IgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig#description() description}
     *    .withOperandSupplier(org.apache.calcite.plan.RelRule.OperandTransform) // optional {@link IgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig#operandSupplier() operandSupplier}
     *    .withSmart(boolean) // optional {@link IgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig#isSmart() smart}
     *    .withPredicate(org.apache.calcite.rel.rules.FilterJoinRule.Predicate) // required {@link IgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig#getPredicate() predicate}
     *    .build();
     * </pre>
     * @return A new IgniteJoinConditionPushRuleConfig builder
     */
    public static ImmutableIgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig.Builder builder() {
      return new ImmutableIgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig.Builder();
    }

    /**
     * Builds instances of type {@link ImmutableIgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig IgniteJoinConditionPushRuleConfig}.
     * Initialize attributes and then invoke the {@link #build()} method to create an
     * immutable instance.
     * <p><em>{@code Builder} is not thread-safe and generally should not be stored in a field or collection,
     * but instead used immediately to create instances.</em>
     */
    @Generated(from = "IgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig", generator = "Immutables")
    @NotThreadSafe
    public static final class Builder {
      private static final long INIT_BIT_PREDICATE = 0x1L;
      private static final long OPT_BIT_SMART = 0x1L;
      private long initBits = 0x1L;
      private long optBits;

      private @Nullable RelBuilderFactory relBuilderFactory;
      private @Nullable @org.checkerframework.checker.nullness.qual.Nullable String description;
      private @Nullable RelRule.OperandTransform operandSupplier;
      private boolean smart;
      private @Nullable FilterJoinRule.Predicate predicate;

      private Builder() {
      }

      /**
       * Fill a builder with attribute values from the provided {@code org.apache.calcite.rel.rules.FilterJoinRule.Config} instance.
       * @param instance The instance from which to copy values
       * @return {@code this} builder for use in a chained invocation
       */
      @CanIgnoreReturnValue 
      public final Builder from(FilterJoinRule.Config instance) {
        Objects.requireNonNull(instance, "instance");
        mergeInternal(instance);
        return this;
      }

      /**
       * Fill a builder with attribute values from the provided {@code org.apache.ignite.internal.sql.engine.rule.logical.IgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig} instance.
       * @param instance The instance from which to copy values
       * @return {@code this} builder for use in a chained invocation
       */
      @CanIgnoreReturnValue 
      public final Builder from(IgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig instance) {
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
        if (object instanceof FilterJoinRule.Config) {
          FilterJoinRule.Config instance = (FilterJoinRule.Config) object;
          if ((bits & 0x1L) == 0) {
            @org.checkerframework.checker.nullness.qual.Nullable String descriptionValue = instance.description();
            if (descriptionValue != null) {
              withDescription(descriptionValue);
            }
            bits |= 0x1L;
          }
          if ((bits & 0x8L) == 0) {
            this.withPredicate(instance.getPredicate());
            bits |= 0x8L;
          }
          if ((bits & 0x2L) == 0) {
            this.withRelBuilderFactory(instance.relBuilderFactory());
            bits |= 0x2L;
          }
          if ((bits & 0x10L) == 0) {
            this.withOperandSupplier(instance.operandSupplier());
            bits |= 0x10L;
          }
          if ((bits & 0x4L) == 0) {
            this.withSmart(instance.isSmart());
            bits |= 0x4L;
          }
        }
        if (object instanceof IgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig) {
          IgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig instance = (IgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig) object;
          if ((bits & 0x1L) == 0) {
            @org.checkerframework.checker.nullness.qual.Nullable String descriptionValue = instance.description();
            if (descriptionValue != null) {
              withDescription(descriptionValue);
            }
            bits |= 0x1L;
          }
          if ((bits & 0x8L) == 0) {
            this.withPredicate(instance.getPredicate());
            bits |= 0x8L;
          }
          if ((bits & 0x2L) == 0) {
            this.withRelBuilderFactory(instance.relBuilderFactory());
            bits |= 0x2L;
          }
          if ((bits & 0x10L) == 0) {
            this.withOperandSupplier(instance.operandSupplier());
            bits |= 0x10L;
          }
          if ((bits & 0x4L) == 0) {
            this.withSmart(instance.isSmart());
            bits |= 0x4L;
          }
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
          if ((bits & 0x10L) == 0) {
            this.withOperandSupplier(instance.operandSupplier());
            bits |= 0x10L;
          }
        }
      }

      /**
       * Initializes the value for the {@link IgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig#relBuilderFactory() relBuilderFactory} attribute.
       * <p><em>If not set, this attribute will have a default value as returned by the initializer of {@link IgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig#relBuilderFactory() relBuilderFactory}.</em>
       * @param relBuilderFactory The value for relBuilderFactory 
       * @return {@code this} builder for use in a chained invocation
       */
      @CanIgnoreReturnValue 
      public final Builder withRelBuilderFactory(RelBuilderFactory relBuilderFactory) {
        this.relBuilderFactory = Objects.requireNonNull(relBuilderFactory, "relBuilderFactory");
        return this;
      }

      /**
       * Initializes the value for the {@link IgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig#description() description} attribute.
       * @param description The value for description (can be {@code null})
       * @return {@code this} builder for use in a chained invocation
       */
      @CanIgnoreReturnValue 
      public final Builder withDescription(@Nullable @org.checkerframework.checker.nullness.qual.Nullable String description) {
        this.description = description;
        return this;
      }

      /**
       * Initializes the value for the {@link IgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig#operandSupplier() operandSupplier} attribute.
       * <p><em>If not set, this attribute will have a default value as returned by the initializer of {@link IgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig#operandSupplier() operandSupplier}.</em>
       * @param operandSupplier The value for operandSupplier 
       * @return {@code this} builder for use in a chained invocation
       */
      @CanIgnoreReturnValue 
      public final Builder withOperandSupplier(RelRule.OperandTransform operandSupplier) {
        this.operandSupplier = Objects.requireNonNull(operandSupplier, "operandSupplier");
        return this;
      }

      /**
       * Initializes the value for the {@link IgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig#isSmart() smart} attribute.
       * <p><em>If not set, this attribute will have a default value as returned by the initializer of {@link IgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig#isSmart() smart}.</em>
       * @param smart The value for smart 
       * @return {@code this} builder for use in a chained invocation
       */
      @CanIgnoreReturnValue 
      public final Builder withSmart(boolean smart) {
        this.smart = smart;
        optBits |= OPT_BIT_SMART;
        return this;
      }

      /**
       * Initializes the value for the {@link IgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig#getPredicate() predicate} attribute.
       * @param predicate The value for predicate 
       * @return {@code this} builder for use in a chained invocation
       */
      @CanIgnoreReturnValue 
      public final Builder withPredicate(FilterJoinRule.Predicate predicate) {
        this.predicate = Objects.requireNonNull(predicate, "predicate");
        initBits &= ~INIT_BIT_PREDICATE;
        return this;
      }

      /**
       * Builds a new {@link ImmutableIgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig IgniteJoinConditionPushRuleConfig}.
       * @return An immutable instance of IgniteJoinConditionPushRuleConfig
       * @throws java.lang.IllegalStateException if any required attributes are missing
       */
      public ImmutableIgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig build() {
        if (initBits != 0) {
          throw new IllegalStateException(formatRequiredAttributesMessage());
        }
        return new ImmutableIgniteJoinConditionPushRule.IgniteJoinConditionPushRuleConfig(this);
      }

      private boolean smartIsSet() {
        return (optBits & OPT_BIT_SMART) != 0;
      }

      private String formatRequiredAttributesMessage() {
        List<String> attributes = new ArrayList<>();
        if ((initBits & INIT_BIT_PREDICATE) != 0) attributes.add("predicate");
        return "Cannot build IgniteJoinConditionPushRuleConfig, some of required attributes are not set " + attributes;
      }
    }
  }
}
