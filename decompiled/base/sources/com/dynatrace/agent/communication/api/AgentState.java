package com.dynatrace.agent.communication.api;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: AgentState.kt */
/* loaded from: classes.dex */
public abstract class AgentState {
    public /* synthetic */ AgentState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private AgentState() {
    }

    /* compiled from: AgentState.kt */
    /* loaded from: classes.dex */
    public static final class Enabled extends AgentState {
        private final boolean onlyHighPriorityEvents;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Enabled) && this.onlyHighPriorityEvents == ((Enabled) obj).onlyHighPriorityEvents;
        }

        public int hashCode() {
            return Boolean.hashCode(this.onlyHighPriorityEvents);
        }

        public String toString() {
            return "Enabled(onlyHighPriorityEvents=" + this.onlyHighPriorityEvents + ')';
        }

        public Enabled(boolean z) {
            super(null);
            this.onlyHighPriorityEvents = z;
        }

        public final boolean getOnlyHighPriorityEvents() {
            return this.onlyHighPriorityEvents;
        }
    }

    /* compiled from: AgentState.kt */
    /* loaded from: classes.dex */
    public static final class Disabled extends AgentState {
        public static final Disabled INSTANCE = new Disabled();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Disabled);
        }

        public int hashCode() {
            return 264509867;
        }

        public String toString() {
            return "Disabled";
        }

        private Disabled() {
            super(null);
        }
    }
}
