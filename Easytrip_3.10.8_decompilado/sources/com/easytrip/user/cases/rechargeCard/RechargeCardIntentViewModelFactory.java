package com.easytrip.user.cases.rechargeCard;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.easytrip.user.core.data.ReviewAppManager;
import com.easytrip.user.core.data.TokenManager;
import com.easytrip.user.core.datasource.rechargeCard.RechargeCardIntentDatasource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* compiled from: RechargeCardIntentViewModelFactory.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J%\u0010\u0007\u001a\u0002H\b\"\b\b\u0000\u0010\b*\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\b0\u000bH\u0016¢\u0006\u0002\u0010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/easytrip/user/cases/rechargeCard/RechargeCardIntentViewModelFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "tokenManager", "Lcom/easytrip/user/core/data/TokenManager;", "reviewAppManager", "Lcom/easytrip/user/core/data/ReviewAppManager;", "(Lcom/easytrip/user/core/data/TokenManager;Lcom/easytrip/user/core/data/ReviewAppManager;)V", "create", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class RechargeCardIntentViewModelFactory implements ViewModelProvider.Factory {
    private final ReviewAppManager reviewAppManager;
    private final TokenManager tokenManager;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
    }

    public RechargeCardIntentViewModelFactory(TokenManager tokenManager, ReviewAppManager reviewAppManager) {
        Intrinsics.checkNotNullParameter(tokenManager, "tokenManager");
        Intrinsics.checkNotNullParameter(reviewAppManager, "reviewAppManager");
        this.tokenManager = tokenManager;
        this.reviewAppManager = reviewAppManager;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(RechargeCardIntentViewModel.class)) {
            return new RechargeCardIntentViewModel(new RechargeCardIntentDatasource(this.tokenManager), this.reviewAppManager);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
