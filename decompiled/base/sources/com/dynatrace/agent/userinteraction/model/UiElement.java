package com.dynatrace.agent.userinteraction.model;

import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UiElement.kt */
/* loaded from: classes.dex */
public final class UiElement {
    private final List components;
    private final String id;
    private final Name name;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UiElement)) {
            return false;
        }
        UiElement uiElement = (UiElement) obj;
        return Intrinsics.areEqual(this.name, uiElement.name) && Intrinsics.areEqual(this.components, uiElement.components) && Intrinsics.areEqual(this.id, uiElement.id);
    }

    public int hashCode() {
        return (((this.name.hashCode() * 31) + this.components.hashCode()) * 31) + this.id.hashCode();
    }

    public String toString() {
        return "UiElement(name=" + this.name + ", components=" + this.components + ", id=" + this.id + ')';
    }

    public UiElement(Name name, List components, String id) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(components, "components");
        Intrinsics.checkNotNullParameter(id, "id");
        this.name = name;
        this.components = components;
        this.id = id;
    }

    public final Name getName() {
        return this.name;
    }

    public final List getComponents() {
        return this.components;
    }

    public final String getId() {
        return this.id;
    }

    /* compiled from: UiElement.kt */
    /* loaded from: classes.dex */
    public static final class Name {
        private final Origin origin;
        private final String value;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Name)) {
                return false;
            }
            Name name = (Name) obj;
            return Intrinsics.areEqual(this.value, name.value) && this.origin == name.origin;
        }

        public int hashCode() {
            return (this.value.hashCode() * 31) + this.origin.hashCode();
        }

        public String toString() {
            return "Name(value=" + this.value + ", origin=" + this.origin + ')';
        }

        public Name(String value, Origin origin) {
            Intrinsics.checkNotNullParameter(value, "value");
            Intrinsics.checkNotNullParameter(origin, "origin");
            this.value = value;
            this.origin = origin;
        }

        public final String getValue() {
            return this.value;
        }

        public final Origin getOrigin() {
            return this.origin;
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: UiElement.kt */
        /* loaded from: classes.dex */
        public static final class Origin {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Origin[] $VALUES;
            public static final Origin TEXT = new Origin("TEXT", 0);
            public static final Origin MASKED = new Origin("MASKED", 1);
            public static final Origin COMPONENT = new Origin("COMPONENT", 2);

            private static final /* synthetic */ Origin[] $values() {
                return new Origin[]{TEXT, MASKED, COMPONENT};
            }

            private Origin(String str, int i) {
            }

            static {
                Origin[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }

            public static Origin valueOf(String str) {
                return (Origin) Enum.valueOf(Origin.class, str);
            }

            public static Origin[] values() {
                return (Origin[]) $VALUES.clone();
            }
        }
    }
}
