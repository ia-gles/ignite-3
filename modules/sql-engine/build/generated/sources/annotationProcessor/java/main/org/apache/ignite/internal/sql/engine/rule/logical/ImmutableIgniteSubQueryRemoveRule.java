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
import org.apache.calcite.tools.RelBuilderFactory;
import org.immutables.value.Generated;

/**
 * {@code ImmutableIgniteSubQueryRemoveRule} contains immutable implementation classes generated from
 * abstract value types defined as nested inside {@link IgniteSubQueryRemoveRule}.
 * @see ImmutableIgniteSubQueryRemoveRule.Config
 */
@Generated(from = "IgniteSubQueryRemoveRule", generator = "Immutables")
@SuppressWarnings({"all"})
@ParametersAreNonnullByDefault
@javax.annotation.processing.Generated("org.immutables.processor.ProxyProcessor")
final class ImmutableIgniteSubQueryRemoveRule {
  private ImmutableIgniteSubQueryRemoveRule() {}

  /**
   * Immutable implementation of {@link IgniteSubQueryRemoveRule.Config}.
   * <p>
   * Use the builder to create immutable instances:
   * {@code ImmutableIgniteSubQueryRemoveRule.Config.builder()}.
   */
  @Generated(from = "IgniteSubQueryRemoveRule.Config", generator = "Immutables")
  @Immutable
  @CheckReturnValue
  static final class Config
      implements IgniteSubQueryRemoveRule.Config {
    private final RelBuilderFactory relBuilderFactory;
    private final @Nullable @org.checkerframework.checker.nullness.qual.Nullable String description;
    private final RelRule.OperandTransform operandSupplier;
    private final RelRule.MatchHandler<IgniteSubQueryRemoveRule> matchHandler;

    private Config(ImmutableIgniteSubQueryRemoveRule.Config.Builder builder) {
      this.description = builder.description;
      this.matchHandler = builder.matchHandler;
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
        RelRule.MatchHandler<IgniteSubQueryRemoveRule> matchHandler) {
      this.relBuilderFactory = relBuilderFactory;
      this.description = description;
      this.operandSupplier = operandSupplier;
      this.matchHandler = matchHandler;
      this.initShim = null;
    }

    private static final byte STAGE_INITIALIZING = -1;
    private static final byte STAGE_UNINITIALIZED = 0;
    private static final byte STAGE_INITIALIZED = 1;
    @SuppressWarnings("Immutable")
    private transient volatile InitShim initShim = new InitShim();

    @Generated(from = "IgniteSubQueryRemoveRule.Config", generator = "Immutables")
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
      return IgniteSubQueryRemoveRule.Config.super.relBuilderFactory();
    }

    private RelRule.OperandTransform operandSupplierInitialize() {
      return IgniteSubQueryRemoveRule.Config.super.operandSupplier();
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
     * @return The value of the {@code matchHandler} attribute
     */
    @Override
    public RelRule.MatchHandler<IgniteSubQueryRemoveRule> matchHandler() {
      return matchHandler;
    }

    /**
     * Copy the current immutable object by setting a value for the {@link IgniteSubQueryRemoveRule.Config#relBuilderFactory() relBuilderFactory} attribute.
     * A shallow reference equality check is used to prevent copying of the same value by returning {@code this}.
     * @param value A new value for relBuilderFactory
     * @return A modified copy or the {@code this} object
     */
    public final ImmutableIgniteSubQueryRemoveRule.Config withRelBuilderFactory(RelBuilderFactory value) {
      if (this.relBuilderFactory == value) return this;
      RelBuilderFactory newValue = Objects.requireNonNull(value, "relBuilderFactory");
      return new ImmutableIgniteSubQueryRemoveRule.Config(newValue, this.description, this.operandSupplier, this.matchHandler);
    }

    /**
     * Copy the current immutable object by setting a value for the {@link IgniteSubQueryRemoveRule.Config#description() description} attribute.
     * An equals check used to prevent copying of the same value by returning {@code this}.
     * @param value A new value for description (can be {@code null})
     * @return A modified copy or the {@code this} object
     */
    public final ImmutableIgniteSubQueryRemoveRule.Config withDescription(@Nullable @org.checkerframework.checker.nullness.qual.Nullable String value) {
      if (Objects.equals(this.description, value)) return this;
      return new ImmutableIgniteSubQueryRemoveRule.Config(this.relBuilderFactory, value, this.operandSupplier, this.matchHandler);
    }

    /**
     * Copy the current immutable object by setting a value for the {@link IgniteSubQueryRemoveRule.Config#operandSupplier() operandSupplier} attribute.
     * A shallow reference equality check is used to prevent copying of the same value by returning {@code this}.
     * @param value A new value for operandSupplier
     * @return A modified copy or the {@code this} object
     */
    public final ImmutableIgniteSubQueryRemoveRule.Config withOperandSupplier(RelRule.OperandTransform value) {
      if (this.operandSupplier == value) return this;
      RelRule.OperandTransform newValue = Objects.requireNonNull(value, "operandSupplier");
      return new ImmutableIgniteSubQueryRemoveRule.Config(this.relBuilderFactory, this.description, newValue, this.matchHandler);
    }

    /**
     * Copy the current immutable object by setting a value for the {@link IgniteSubQueryRemoveRule.Config#matchHandler() matchHandler} attribute.
     * A shallow reference equality check is used to prevent copying of the same value by returning {@code this}.
     * @param value A new value for matchHandler
     * @return A modified copy or the {@code this} object
     */
    public final ImmutableIgniteSubQueryRemoveRule.Config withMatchHandler(RelRule.MatchHandler<IgniteSubQueryRemoveRule> value) {
      if (this.matchHandler == value) return this;
      RelRule.MatchHandler<IgniteSubQueryRemoveRule> newValue = Objects.requireNonNull(value, "matchHandler");
      return new ImmutableIgniteSubQueryRemoveRule.Config(this.relBuilderFactory, this.description, this.operandSupplier, newValue);
    }

    /**
     * This instance is equal to all instances of {@code Config} that have equal attribute values.
     * @return {@code true} if {@code this} is equal to {@code another} instance
     */
    @Override
    public boolean equals(@Nullable Object another) {
      if (this == another) return true;
      return another instanceof ImmutableIgniteSubQueryRemoveRule.Config
          && equalsByValue((ImmutableIgniteSubQueryRemoveRule.Config) another);
    }

    private boolean equalsByValue(ImmutableIgniteSubQueryRemoveRule.Config another) {
      return relBuilderFactory.equals(another.relBuilderFactory)
          && Objects.equals(description, another.description)
          && operandSupplier.equals(another.operandSupplier)
          && matchHandler.equals(another.matchHandler);
    }

    /**
     * Computes a hash code from attributes: {@code relBuilderFactory}, {@code description}, {@code operandSupplier}, {@code matchHandler}.
     * @return hashCode value
     */
    @Override
    public int hashCode() {
      @Var int h = 5381;
      h += (h << 5) + relBuilderFactory.hashCode();
      h += (h << 5) + Objects.hashCode(description);
      h += (h << 5) + operandSupplier.hashCode();
      h += (h << 5) + matchHandler.hashCode();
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
          .add("matchHandler", matchHandler)
          .toString();
    }

    /**
     * Creates an immutable copy of a {@link IgniteSubQueryRemoveRule.Config} value.
     * Uses accessors to get values to initialize the new immutable instance.
     * If an instance is already immutable, it is returned as is.
     * @param instance The instance to copy
     * @return A copied immutable Config instance
     */
    public static ImmutableIgniteSubQueryRemoveRule.Config copyOf(IgniteSubQueryRemoveRule.Config instance) {
      if (instance instanceof ImmutableIgniteSubQueryRemoveRule.Config) {
        return (ImmutableIgniteSubQueryRemoveRule.Config) instance;
      }
      return ImmutableIgniteSubQueryRemoveRule.Config.builder()
          .from(instance)
          .build();
    }

    /**
     * Creates a builder for {@link ImmutableIgniteSubQueryRemoveRule.Config Config}.
     * <pre>
     * ImmutableIgniteSubQueryRemoveRule.Config.builder()
     *    .withRelBuilderFactory(org.apache.calcite.tools.RelBuilderFactory) // optional {@link IgniteSubQueryRemoveRule.Config#relBuilderFactory() relBuilderFactory}
     *    .withDescription(String | null) // nullable {@link IgniteSubQueryRemoveRule.Config#description() description}
     *    .withOperandSupplier(org.apache.calcite.plan.RelRule.OperandTransform) // optional {@link IgniteSubQueryRemoveRule.Config#operandSupplier() operandSupplier}
     *    .withMatchHandler(org.apache.calcite.plan.RelRule.MatchHandler&lt;org.apache.ignite.internal.sql.engine.rule.logical.IgniteSubQueryRemoveRule&gt;) // required {@link IgniteSubQueryRemoveRule.Config#matchHandler() matchHandler}
     *    .build();
     * </pre>
     * @return A new Config builder
     */
    public static ImmutableIgniteSubQueryRemoveRule.Config.Builder builder() {
      return new ImmutableIgniteSubQueryRemoveRule.Config.Builder();
    }

    /**
     * Builds instances of type {@link ImmutableIgniteSubQueryRemoveRule.Config Config}.
     * Initialize attributes and then invoke the {@link #build()} method to create an
     * immutable instance.
     * <p><em>{@code Builder} is not thread-safe and generally should not be stored in a field or collection,
     * but instead used immediately to create instances.</em>
     */
    @Generated(from = "IgniteSubQueryRemoveRule.Config", generator = "Immutables")
    @NotThreadSafe
    public static final class Builder {
      private static final long INIT_BIT_MATCH_HANDLER = 0x1L;
      private long initBits = 0x1L;

      private @Nullable RelBuilderFactory relBuilderFactory;
      private @Nullable @org.checkerframework.checker.nullness.qual.Nullable String description;
      private @Nullable RelRule.OperandTransform operandSupplier;
      private @Nullable RelRule.MatchHandler<IgniteSubQueryRemoveRule> matchHandler;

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
       * Fill a builder with attribute values from the provided {@code org.apache.ignite.internal.sql.engine.rule.logical.IgniteSubQueryRemoveRule.Config} instance.
       * @param instance The instance from which to copy values
       * @return {@code this} builder for use in a chained invocation
       */
      @CanIgnoreReturnValue 
      public final Builder from(IgniteSubQueryRemoveRule.Config instance) {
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
        if (object instanceof IgniteSubQueryRemoveRule.Config) {
          IgniteSubQueryRemoveRule.Config instance = (IgniteSubQueryRemoveRule.Config) object;
          if ((bits & 0x1L) == 0) {
            @org.checkerframework.checker.nullness.qual.Nullable String descriptionValue = instance.description();
            if (descriptionValue != null) {
              withDescription(descriptionValue);
            }
            bits |= 0x1L;
          }
          this.withMatchHandler(instance.matchHandler());
          if ((bits & 0x2L) == 0) {
            this.withRelBuilderFactory(instance.relBuilderFactory());
            bits |= 0x2L;
          }
          if ((bits & 0x4L) == 0) {
            this.withOperandSupplier(instance.operandSupplier());
            bits |= 0x4L;
          }
        }
      }

      /**
       * Initializes the value for the {@link IgniteSubQueryRemoveRule.Config#relBuilderFactory() relBuilderFactory} attribute.
       * <p><em>If not set, this attribute will have a default value as returned by the initializer of {@link IgniteSubQueryRemoveRule.Config#relBuilderFactory() relBuilderFactory}.</em>
       * @param relBuilderFactory The value for relBuilderFactory 
       * @return {@code this} builder for use in a chained invocation
       */
      @CanIgnoreReturnValue 
      public final Builder withRelBuilderFactory(RelBuilderFactory relBuilderFactory) {
        this.relBuilderFactory = Objects.requireNonNull(relBuilderFactory, "relBuilderFactory");
        return this;
      }

      /**
       * Initializes the value for the {@link IgniteSubQueryRemoveRule.Config#description() description} attribute.
       * @param description The value for description (can be {@code null})
       * @return {@code this} builder for use in a chained invocation
       */
      @CanIgnoreReturnValue 
      public final Builder withDescription(@Nullable @org.checkerframework.checker.nullness.qual.Nullable String description) {
        this.description = description;
        return this;
      }

      /**
       * Initializes the value for the {@link IgniteSubQueryRemoveRule.Config#operandSupplier() operandSupplier} attribute.
       * <p><em>If not set, this attribute will have a default value as returned by the initializer of {@link IgniteSubQueryRemoveRule.Config#operandSupplier() operandSupplier}.</em>
       * @param operandSupplier The value for operandSupplier 
       * @return {@code this} builder for use in a chained invocation
       */
      @CanIgnoreReturnValue 
      public final Builder withOperandSupplier(RelRule.OperandTransform operandSupplier) {
        this.operandSupplier = Objects.requireNonNull(operandSupplier, "operandSupplier");
        return this;
      }

      /**
       * Initializes the value for the {@link IgniteSubQueryRemoveRule.Config#matchHandler() matchHandler} attribute.
       * @param matchHandler The value for matchHandler 
       * @return {@code this} builder for use in a chained invocation
       */
      @CanIgnoreReturnValue 
      public final Builder withMatchHandler(RelRule.MatchHandler<IgniteSubQueryRemoveRule> matchHandler) {
        this.matchHandler = Objects.requireNonNull(matchHandler, "matchHandler");
        initBits &= ~INIT_BIT_MATCH_HANDLER;
        return this;
      }

      /**
       * Builds a new {@link ImmutableIgniteSubQueryRemoveRule.Config Config}.
       * @return An immutable instance of Config
       * @throws java.lang.IllegalStateException if any required attributes are missing
       */
      public ImmutableIgniteSubQueryRemoveRule.Config build() {
        if (initBits != 0) {
          throw new IllegalStateException(formatRequiredAttributesMessage());
        }
        return new ImmutableIgniteSubQueryRemoveRule.Config(this);
      }

      private String formatRequiredAttributesMessage() {
        List<String> attributes = new ArrayList<>();
        if ((initBits & INIT_BIT_MATCH_HANDLER) != 0) attributes.add("matchHandler");
        return "Cannot build Config, some of required attributes are not set " + attributes;
      }
    }
  }
}
