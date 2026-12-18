package com.dynatrace.agent.lifecycle;

import com.dynatrace.agent.OneAgentStartupEventDispatcher;
import com.dynatrace.agent.common.time.TimeProvider;
import com.dynatrace.agent.di.SessionInformationProvider;
import com.dynatrace.agent.lifecycle.model.AppStartupInstant;
import com.dynatrace.agent.lifecycle.model.AppStartupInstantType;
import com.dynatrace.agent.lifecycle.util.AppStartupLogger;
import com.dynatrace.agent.view.NavigationTracker;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppStartupManagerImpl.kt */
/* loaded from: classes.dex */
public final class AppStartupManagerImpl extends AppStartupManager {

    /* compiled from: AppStartupManagerImpl.kt */
    /* loaded from: classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AppStartupInstantType.values().length];
            try {
                iArr[AppStartupInstantType.APPLICATION_CREATE_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AppStartupInstantType.APPLICATION_CREATE_END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AppStartupInstantType.ACTIVITY_CREATE_START.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AppStartupInstantType.ACTIVITY_CREATE_END.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AppStartupInstantType.ACTIVITY_START_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AppStartupInstantType.ACTIVITY_START_END.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AppStartupInstantType.ACTIVITY_RESUME_START.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[AppStartupInstantType.ACTIVITY_RESUME_END.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppStartupManagerImpl(TimeProvider timeProvider, AppStartupLogger appStartupLogger, OneAgentStartupEventDispatcher rumEventDispatcher, SessionInformationProvider sessionInformationProvider, NavigationTracker navigationTracker, Function0 visibilityStatusProvider) {
        super(timeProvider, appStartupLogger, rumEventDispatcher, sessionInformationProvider, navigationTracker, visibilityStatusProvider);
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(appStartupLogger, "appStartupLogger");
        Intrinsics.checkNotNullParameter(rumEventDispatcher, "rumEventDispatcher");
        Intrinsics.checkNotNullParameter(sessionInformationProvider, "sessionInformationProvider");
        Intrinsics.checkNotNullParameter(navigationTracker, "navigationTracker");
        Intrinsics.checkNotNullParameter(visibilityStatusProvider, "visibilityStatusProvider");
    }

    @Override // com.dynatrace.agent.lifecycle.AppStartupManager
    public void onInstant(AppStartupInstantType appStartupInstantType) {
        Intrinsics.checkNotNullParameter(appStartupInstantType, "appStartupInstantType");
        if (canProcessPhase()) {
            long millisSinceEpoch = getTimeProvider().millisSinceEpoch();
            switch (WhenMappings.$EnumSwitchMapping$0[appStartupInstantType.ordinal()]) {
                case 1:
                    addInstant(new AppStartupInstant(AppStartupInstantType.APPLICATION_CREATE_START, millisSinceEpoch));
                    break;
                case 2:
                    break;
                case 3:
                    if (!getInstants().isEmpty() && ((AppStartupInstant) CollectionsKt.last(getInstants())).getType() == AppStartupInstantType.APPLICATION_CREATE_START) {
                        addInstant(new AppStartupInstant(AppStartupInstantType.APPLICATION_CREATE_END, millisSinceEpoch));
                        logEndPhase();
                    }
                    addInstant(new AppStartupInstant(AppStartupInstantType.ACTIVITY_CREATE_START, millisSinceEpoch));
                    break;
                case 4:
                    addInstant(new AppStartupInstant(AppStartupInstantType.ACTIVITY_CREATE_END, millisSinceEpoch));
                    logEndPhase();
                    break;
                case 5:
                    addInstant(new AppStartupInstant(AppStartupInstantType.ACTIVITY_START_START, millisSinceEpoch));
                    break;
                case 6:
                    addInstant(new AppStartupInstant(AppStartupInstantType.ACTIVITY_START_END, millisSinceEpoch));
                    logEndPhase();
                    break;
                case 7:
                    addInstant(new AppStartupInstant(AppStartupInstantType.ACTIVITY_RESUME_START, millisSinceEpoch));
                    break;
                case 8:
                    addInstant(new AppStartupInstant(AppStartupInstantType.ACTIVITY_RESUME_END, millisSinceEpoch));
                    logEndPhase();
                    onStartupEnd();
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            if (getInstants().size() == 1) {
                onStartupBegin();
            }
        }
    }
}
