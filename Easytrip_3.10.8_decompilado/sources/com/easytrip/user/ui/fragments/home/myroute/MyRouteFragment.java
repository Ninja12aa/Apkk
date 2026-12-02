package com.easytrip.user.ui.fragments.home.myroute;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ActivityCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.easytrip.user.R;
import com.easytrip.user.cases.myroute.calculateroute.CalculateRouteFormState;
import com.easytrip.user.cases.myroute.calculateroute.CalculateRouteStoreRequestViewModel;
import com.easytrip.user.cases.myroute.calculateroute.CalculateRouteStoreRequestViewModelFactory;
import com.easytrip.user.cases.myroute.calculateroute.CalculateRouteViewModel;
import com.easytrip.user.cases.myroute.calculateroute.CalculateRouteViewModelFactory;
import com.easytrip.user.core.ExtensionFunctionsKt;
import com.easytrip.user.core.PolylineEncoderDecoder;
import com.easytrip.user.core.data.ReviewAppManager;
import com.easytrip.user.core.data.TokenManager;
import com.easytrip.user.core.models.myroute.calculateroute.ActionsObject;
import com.easytrip.user.core.models.myroute.calculateroute.CalculateRouteData;
import com.easytrip.user.core.models.myroute.calculateroute.CalculateRouteResponse;
import com.easytrip.user.core.models.myroute.calculateroute.CalculateRouteStoreRequestData;
import com.easytrip.user.core.models.myroute.calculateroute.CalculateRouteStoreRequestResponse;
import com.easytrip.user.core.models.myroute.calculateroute.CasetasObject;
import com.easytrip.user.core.models.myroute.calculateroute.CasetasObjectInside;
import com.easytrip.user.core.models.myroute.calculateroute.PositionObject;
import com.easytrip.user.core.models.myroute.calculateroute.RoutesObject;
import com.easytrip.user.core.models.myroute.calculateroute.SectionsObject;
import com.easytrip.user.core.models.myroute.calculateroute.TravelSummaryObject;
import com.easytrip.user.core.util.EasytripUtils;
import com.easytrip.user.core.util.Event;
import com.easytrip.user.core.util.Resource;
import com.easytrip.user.core.util.Status;
import com.easytrip.user.databinding.FragmentMyRouteBinding;
import com.easytrip.user.ui.adapter.CasetasMapAdapter;
import com.easytrip.user.ui.adapter.IndicationsMapAdapter;
import com.easytrip.user.ui.fragments.BaseFragment;
import com.easytrip.user.ui.fragments.home.myroute.MyRouteFragmentDirections;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapsInitializer;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.OnMapsSdkInitializedCallback;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.analytics.ktx.ParametersBuilder;
import com.google.maps.android.PolyUtil;
import com.huawei.location.lite.common.log.logwrite.LogWriteConstants;
import com.onesignal.location.internal.common.LocationConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: MyRouteFragment.kt */
@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010$\u001a\u00020%H\u0002J\b\u0010&\u001a\u00020'H\u0002J\b\u0010(\u001a\u00020%H\u0002J\b\u0010)\u001a\u00020%H\u0002J\u0018\u0010*\u001a\u00020%2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001bH\u0002J\b\u0010+\u001a\u00020%H\u0003J\b\u0010,\u001a\u00020'H\u0002J\u0012\u0010-\u001a\u00020%2\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J\u0012\u00100\u001a\u00020%2\b\u00101\u001a\u0004\u0018\u000102H\u0016J$\u00103\u001a\u00020/2\u0006\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u0001072\b\u00101\u001a\u0004\u0018\u000102H\u0016J\b\u00108\u001a\u00020%H\u0016J\b\u00109\u001a\u00020%H\u0016J\u0010\u0010:\u001a\u00020%2\u0006\u0010;\u001a\u00020#H\u0016J\u0010\u0010<\u001a\u00020%2\u0006\u0010=\u001a\u00020>H\u0016J\b\u0010?\u001a\u00020%H\u0016J-\u0010@\u001a\u00020%2\u0006\u0010A\u001a\u00020B2\u000e\u0010C\u001a\n\u0012\u0006\b\u0001\u0012\u00020E0D2\u0006\u0010F\u001a\u00020GH\u0016¢\u0006\u0002\u0010HJ\b\u0010I\u001a\u00020%H\u0016J\u001a\u0010J\u001a\u00020%2\u0006\u0010K\u001a\u00020/2\b\u00101\u001a\u0004\u0018\u000102H\u0016J\b\u0010L\u001a\u00020%H\u0003J\b\u0010M\u001a\u00020%H\u0002J\b\u0010N\u001a\u00020%H\u0002J\u0010\u0010O\u001a\u00020%2\u0006\u0010P\u001a\u00020'H\u0002J\u0010\u0010Q\u001a\u00020%2\u0006\u0010R\u001a\u00020SH\u0002J\u0018\u0010T\u001a\u00020%2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001bH\u0002J\u0018\u0010U\u001a\u00020%2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001bH\u0003J\u0016\u0010V\u001a\u00020%2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0WH\u0002J\u0018\u0010X\u001a\u00020%2\u000e\u0010Y\u001a\n\u0012\u0004\u0012\u00020Z\u0018\u00010WH\u0002J\u0010\u0010[\u001a\u00020%2\u0006\u0010\\\u001a\u00020EH\u0002J\b\u0010]\u001a\u00020%H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006^"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myroute/MyRouteFragment;", "Lcom/easytrip/user/ui/fragments/BaseFragment;", "Lcom/google/android/gms/maps/OnMapReadyCallback;", "Landroid/view/View$OnClickListener;", "Lcom/google/android/gms/maps/OnMapsSdkInitializedCallback;", "()V", "_binding", "Lcom/easytrip/user/databinding/FragmentMyRouteBinding;", "bottomSheetBehavior", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "calculateRouteStoreRequestViewModel", "Lcom/easytrip/user/cases/myroute/calculateroute/CalculateRouteStoreRequestViewModel;", "getCalculateRouteStoreRequestViewModel", "()Lcom/easytrip/user/cases/myroute/calculateroute/CalculateRouteStoreRequestViewModel;", "calculateRouteStoreRequestViewModel$delegate", "Lkotlin/Lazy;", "calculateRouteViewModel", "Lcom/easytrip/user/cases/myroute/calculateroute/CalculateRouteViewModel;", "getCalculateRouteViewModel", "()Lcom/easytrip/user/cases/myroute/calculateroute/CalculateRouteViewModel;", "calculateRouteViewModel$delegate", "fusedLocationClient", "Lcom/google/android/gms/location/FusedLocationProviderClient;", "geocoder", "Landroid/location/Geocoder;", LogWriteConstants.LATITUDE, "", "listCasetasAux", "", "Lcom/easytrip/user/core/models/myroute/calculateroute/CasetasObjectInside;", LogWriteConstants.LONGITUDE, "mLocationCallback", "Lcom/google/android/gms/location/LocationCallback;", "mMap", "Lcom/google/android/gms/maps/GoogleMap;", "beginLoadingBehavior", "", "checkPermissions", "", "endLoadingBehavior", "functionForBottomSheetCollapsedAndExpanded", "getAddressAndPostalCodeOfCurrentLocation", "getLastLocation", "isLocationEnabled", "onClick", "p0", "Landroid/view/View;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroy", "onLowMemory", "onMapReady", "googleMap", "onMapsSdkInitialized", "renderer", "Lcom/google/android/gms/maps/MapsInitializer$Renderer;", "onPause", "onRequestPermissionsResult", "requestCode", "", "permissions", "", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "onResume", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "requestNewLocationData", "requestPermissions", "sendOtherTimeServiceCalculateRoute", "setBottomSheetVisibility", "isVisible", "showDataInfragment", "calculateRouteData", "Lcom/easytrip/user/core/models/myroute/calculateroute/CalculateRouteData;", "showLocationCDMXInMap", "showMyLocationInMap", "showPinCasetasInMap", "", "showPinIndicationsInMapActions", "actionsList", "Lcom/easytrip/user/core/models/myroute/calculateroute/ActionsObject;", "showPolyline", "polyline", "validationForShowDataInScreen", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class MyRouteFragment extends BaseFragment implements OnMapReadyCallback, View.OnClickListener, OnMapsSdkInitializedCallback {
    private FragmentMyRouteBinding _binding;
    private BottomSheetBehavior<ConstraintLayout> bottomSheetBehavior;

    /* renamed from: calculateRouteStoreRequestViewModel$delegate, reason: from kotlin metadata */
    private final Lazy calculateRouteStoreRequestViewModel;

    /* renamed from: calculateRouteViewModel$delegate, reason: from kotlin metadata */
    private final Lazy calculateRouteViewModel;
    private FusedLocationProviderClient fusedLocationClient;
    private Geocoder geocoder;
    private double latitude;
    private List<CasetasObjectInside> listCasetasAux;
    private double longitude;
    private final LocationCallback mLocationCallback = new LocationCallback() { // from class: com.easytrip.user.ui.fragments.home.myroute.MyRouteFragment$mLocationCallback$1
        @Override // com.google.android.gms.location.LocationCallback
        public void onLocationResult(LocationResult locationResult) {
            Intrinsics.checkNotNullParameter(locationResult, "locationResult");
            Location lastLocation = locationResult.getLastLocation();
            MyRouteFragment.this.longitude = lastLocation != null ? lastLocation.getLongitude() : 0.0d;
            MyRouteFragment.this.latitude = lastLocation != null ? lastLocation.getLatitude() : 0.0d;
        }
    };
    private GoogleMap mMap;

    @Override // com.google.android.gms.maps.OnMapsSdkInitializedCallback
    public void onMapsSdkInitialized(MapsInitializer.Renderer renderer) {
        Intrinsics.checkNotNullParameter(renderer, "renderer");
    }

    private final CalculateRouteStoreRequestViewModel getCalculateRouteStoreRequestViewModel() {
        return (CalculateRouteStoreRequestViewModel) this.calculateRouteStoreRequestViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CalculateRouteViewModel getCalculateRouteViewModel() {
        return (CalculateRouteViewModel) this.calculateRouteViewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(requireContext());
        Intrinsics.checkNotNullExpressionValue(firebaseAnalytics, "getInstance(...)");
        ParametersBuilder parametersBuilder = new ParametersBuilder();
        parametersBuilder.param(FirebaseAnalytics.Param.SCREEN_NAME, "My route");
        firebaseAnalytics.logEvent(FirebaseAnalytics.Event.SCREEN_VIEW, parametersBuilder.getZza());
        MapsInitializer.initialize(requireContext(), MapsInitializer.Renderer.LATEST, this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ViewDataBinding inflate = DataBindingUtil.inflate(getLayoutInflater(), R.layout.fragment_my_route, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        FragmentMyRouteBinding fragmentMyRouteBinding = (FragmentMyRouteBinding) inflate;
        this._binding = fragmentMyRouteBinding;
        if (fragmentMyRouteBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyRouteBinding = null;
        }
        View root = fragmentMyRouteBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FragmentMyRouteBinding fragmentMyRouteBinding = this._binding;
        FragmentMyRouteBinding fragmentMyRouteBinding2 = null;
        if (fragmentMyRouteBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyRouteBinding = null;
        }
        fragmentMyRouteBinding.contentMapMyRoute.flContainerMapa.onCreate(savedInstanceState);
        FragmentMyRouteBinding fragmentMyRouteBinding3 = this._binding;
        if (fragmentMyRouteBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyRouteBinding3 = null;
        }
        fragmentMyRouteBinding3.contentMapMyRoute.flContainerMapa.getMapAsync(this);
        FusedLocationProviderClient fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient((Activity) requireActivity());
        Intrinsics.checkNotNullExpressionValue(fusedLocationProviderClient, "getFusedLocationProviderClient(...)");
        this.fusedLocationClient = fusedLocationProviderClient;
        this.geocoder = new Geocoder(requireContext(), Locale.getDefault());
        FragmentMyRouteBinding fragmentMyRouteBinding4 = this._binding;
        if (fragmentMyRouteBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyRouteBinding4 = null;
        }
        BottomSheetBehavior<ConstraintLayout> from = BottomSheetBehavior.from(fragmentMyRouteBinding4.bottomSheet.bottomSheet);
        Intrinsics.checkNotNullExpressionValue(from, "from(...)");
        this.bottomSheetBehavior = from;
        FragmentMyRouteBinding fragmentMyRouteBinding5 = this._binding;
        if (fragmentMyRouteBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyRouteBinding5 = null;
        }
        fragmentMyRouteBinding5.bottomSheet.rvCasetas.setLayoutManager(new LinearLayoutManager(requireContext()));
        FragmentMyRouteBinding fragmentMyRouteBinding6 = this._binding;
        if (fragmentMyRouteBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyRouteBinding6 = null;
        }
        fragmentMyRouteBinding6.bottomSheet.rvIndicaciones.setLayoutManager(new LinearLayoutManager(requireContext()));
        functionForBottomSheetCollapsedAndExpanded();
        FragmentMyRouteBinding fragmentMyRouteBinding7 = this._binding;
        if (fragmentMyRouteBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyRouteBinding7 = null;
        }
        MyRouteFragment myRouteFragment = this;
        fragmentMyRouteBinding7.clContainerStartRoute.setOnClickListener(myRouteFragment);
        FragmentMyRouteBinding fragmentMyRouteBinding8 = this._binding;
        if (fragmentMyRouteBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyRouteBinding8 = null;
        }
        fragmentMyRouteBinding8.clContainerEndRoute.setOnClickListener(myRouteFragment);
        FragmentMyRouteBinding fragmentMyRouteBinding9 = this._binding;
        if (fragmentMyRouteBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentMyRouteBinding2 = fragmentMyRouteBinding9;
        }
        fragmentMyRouteBinding2.btnSearchRoute.setOnClickListener(myRouteFragment);
        getCalculateRouteStoreRequestViewModel().getCalculateRouteForm().observe(getViewLifecycleOwner(), new MyRouteFragment$sam$androidx_lifecycle_Observer$0(new Function1<CalculateRouteFormState, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myroute.MyRouteFragment$onViewCreated$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CalculateRouteFormState calculateRouteFormState) {
                invoke2(calculateRouteFormState);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CalculateRouteFormState calculateRouteFormState) {
                FragmentMyRouteBinding fragmentMyRouteBinding10;
                fragmentMyRouteBinding10 = MyRouteFragment.this._binding;
                if (fragmentMyRouteBinding10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentMyRouteBinding10 = null;
                }
                fragmentMyRouteBinding10.btnSearchRoute.setEnabled(calculateRouteFormState.isDataValid());
            }
        }));
        getCalculateRouteStoreRequestViewModel().getCalculateRouteStoreRequestResource().observe(getViewLifecycleOwner(), new MyRouteFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends CalculateRouteStoreRequestResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myroute.MyRouteFragment$onViewCreated$2

            /* compiled from: MyRouteFragment.kt */
            @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
            /* loaded from: classes3.dex */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[Status.values().length];
                    try {
                        iArr[Status.LOADING.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[Status.ERROR.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[Status.SUCCESS.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends CalculateRouteStoreRequestResponse>> event) {
                invoke2((Event<Resource<CalculateRouteStoreRequestResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<CalculateRouteStoreRequestResponse>> event) {
                CalculateRouteStoreRequestResponse data;
                CalculateRouteViewModel calculateRouteViewModel;
                String str;
                CalculateRouteViewModel calculateRouteViewModel2;
                Resource<CalculateRouteStoreRequestResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    MyRouteFragment myRouteFragment2 = MyRouteFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        myRouteFragment2.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        myRouteFragment2.endLoadingBehavior();
                        myRouteFragment2.showError(myRouteFragment2.getErrorMessageFromResource(contentIfNotHandled));
                        return;
                    }
                    if (i == 3 && (data = contentIfNotHandled.getData()) != null) {
                        calculateRouteViewModel = myRouteFragment2.getCalculateRouteViewModel();
                        CalculateRouteStoreRequestData data2 = data.getData();
                        if (data2 == null || (str = data2.getCode()) == null) {
                            str = "";
                        }
                        calculateRouteViewModel.setUuid(str);
                        calculateRouteViewModel2 = myRouteFragment2.getCalculateRouteViewModel();
                        calculateRouteViewModel2.getCalculateRoute();
                    }
                }
            }
        }));
        getCalculateRouteViewModel().getCalculateRouteResource().observe(getViewLifecycleOwner(), new MyRouteFragment$sam$androidx_lifecycle_Observer$0(new Function1<Event<? extends Resource<? extends CalculateRouteResponse>>, Unit>() { // from class: com.easytrip.user.ui.fragments.home.myroute.MyRouteFragment$onViewCreated$3

            /* compiled from: MyRouteFragment.kt */
            @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
            /* loaded from: classes3.dex */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[Status.values().length];
                    try {
                        iArr[Status.LOADING.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[Status.ERROR.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[Status.SUCCESS.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Event<? extends Resource<? extends CalculateRouteResponse>> event) {
                invoke2((Event<Resource<CalculateRouteResponse>>) event);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Event<Resource<CalculateRouteResponse>> event) {
                CalculateRouteResponse data;
                Resource<CalculateRouteResponse> contentIfNotHandled = event.getContentIfNotHandled();
                if (contentIfNotHandled != null) {
                    MyRouteFragment myRouteFragment2 = MyRouteFragment.this;
                    int i = WhenMappings.$EnumSwitchMapping$0[contentIfNotHandled.getStatus().ordinal()];
                    if (i == 1) {
                        myRouteFragment2.beginLoadingBehavior();
                        return;
                    }
                    if (i == 2) {
                        myRouteFragment2.endLoadingBehavior();
                        myRouteFragment2.showError(myRouteFragment2.getErrorMessageFromResource(contentIfNotHandled));
                        return;
                    }
                    if (i == 3 && (data = contentIfNotHandled.getData()) != null) {
                        CalculateRouteData data2 = data.getData();
                        if (!Intrinsics.areEqual(data2 != null ? data2.getStatus() : null, myRouteFragment2.getString(R.string.pending))) {
                            myRouteFragment2.endLoadingBehavior();
                            CalculateRouteData data3 = data.getData();
                            if (data3 != null) {
                                myRouteFragment2.showDataInfragment(data3);
                                return;
                            }
                            return;
                        }
                        myRouteFragment2.sendOtherTimeServiceCalculateRoute();
                    }
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendOtherTimeServiceCalculateRoute() {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new MyRouteFragment$sendOtherTimeServiceCalculateRoute$1(this, null), 3, null);
    }

    private final void validationForShowDataInScreen() {
        FragmentMyRouteBinding fragmentMyRouteBinding = null;
        if (getCalculateRouteStoreRequestViewModel().getTitleSearchPlaceStart().length() > 0) {
            FragmentMyRouteBinding fragmentMyRouteBinding2 = this._binding;
            if (fragmentMyRouteBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentMyRouteBinding2 = null;
            }
            fragmentMyRouteBinding2.tvStartRoute.setText(getCalculateRouteStoreRequestViewModel().getTitleSearchPlaceStart());
            showLocationCDMXInMap(Double.parseDouble(getCalculateRouteStoreRequestViewModel().getStartX()), Double.parseDouble(getCalculateRouteStoreRequestViewModel().getStartY()));
        }
        if (getCalculateRouteStoreRequestViewModel().getTitleSearchPlaceEnd().length() > 0) {
            FragmentMyRouteBinding fragmentMyRouteBinding3 = this._binding;
            if (fragmentMyRouteBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentMyRouteBinding = fragmentMyRouteBinding3;
            }
            fragmentMyRouteBinding.tvEndRoute.setText(getCalculateRouteStoreRequestViewModel().getTitleSearchPlaceEnd());
            showLocationCDMXInMap(Double.parseDouble(getCalculateRouteStoreRequestViewModel().getEndX()), Double.parseDouble(getCalculateRouteStoreRequestViewModel().getEndY()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void beginLoadingBehavior() {
        FragmentMyRouteBinding fragmentMyRouteBinding = this._binding;
        if (fragmentMyRouteBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyRouteBinding = null;
        }
        fragmentMyRouteBinding.bottomSheet.loader.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void endLoadingBehavior() {
        FragmentMyRouteBinding fragmentMyRouteBinding = this._binding;
        if (fragmentMyRouteBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyRouteBinding = null;
        }
        fragmentMyRouteBinding.bottomSheet.loader.setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View p0) {
        Intrinsics.checkNotNull(p0);
        int id = p0.getId();
        FragmentMyRouteBinding fragmentMyRouteBinding = this._binding;
        FragmentMyRouteBinding fragmentMyRouteBinding2 = null;
        if (fragmentMyRouteBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyRouteBinding = null;
        }
        if (id == fragmentMyRouteBinding.clContainerStartRoute.getId()) {
            MyRouteFragmentDirections.Companion companion = MyRouteFragmentDirections.INSTANCE;
            String string = getString(R.string.direccionOrigen);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            safeNav(companion.actionNavMyRouteToSearchPlaceFragment(string));
            return;
        }
        FragmentMyRouteBinding fragmentMyRouteBinding3 = this._binding;
        if (fragmentMyRouteBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyRouteBinding3 = null;
        }
        if (id == fragmentMyRouteBinding3.clContainerEndRoute.getId()) {
            MyRouteFragmentDirections.Companion companion2 = MyRouteFragmentDirections.INSTANCE;
            String string2 = getString(R.string.direccionDestino);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            safeNav(companion2.actionNavMyRouteToSearchPlaceFragment(string2));
            return;
        }
        FragmentMyRouteBinding fragmentMyRouteBinding4 = this._binding;
        if (fragmentMyRouteBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
        } else {
            fragmentMyRouteBinding2 = fragmentMyRouteBinding4;
        }
        if (id == fragmentMyRouteBinding2.btnSearchRoute.getId()) {
            getCalculateRouteStoreRequestViewModel().getCalculateRouteStoreRequest();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        FragmentMyRouteBinding fragmentMyRouteBinding = this._binding;
        if (fragmentMyRouteBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyRouteBinding = null;
        }
        fragmentMyRouteBinding.contentMapMyRoute.flContainerMapa.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        FragmentMyRouteBinding fragmentMyRouteBinding = this._binding;
        if (fragmentMyRouteBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyRouteBinding = null;
        }
        fragmentMyRouteBinding.contentMapMyRoute.flContainerMapa.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        FragmentMyRouteBinding fragmentMyRouteBinding = this._binding;
        if (fragmentMyRouteBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyRouteBinding = null;
        }
        fragmentMyRouteBinding.contentMapMyRoute.flContainerMapa.onDestroy();
        getCalculateRouteStoreRequestViewModel().setTitleSearchPlaceStart("");
        getCalculateRouteStoreRequestViewModel().setTitleSearchPlaceEnd("");
        getCalculateRouteStoreRequestViewModel().setStartX("");
        getCalculateRouteStoreRequestViewModel().setStartY("");
        getCalculateRouteStoreRequestViewModel().setEndX("");
        getCalculateRouteStoreRequestViewModel().setEndY("");
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        FragmentMyRouteBinding fragmentMyRouteBinding = this._binding;
        if (fragmentMyRouteBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_binding");
            fragmentMyRouteBinding = null;
        }
        fragmentMyRouteBinding.contentMapMyRoute.flContainerMapa.onLowMemory();
    }

    @Override // com.google.android.gms.maps.OnMapReadyCallback
    public void onMapReady(GoogleMap googleMap) {
        String titleSearchPlaceEnd;
        Intrinsics.checkNotNullParameter(googleMap, "googleMap");
        this.mMap = googleMap;
        String titleSearchPlaceStart = getCalculateRouteStoreRequestViewModel().getTitleSearchPlaceStart();
        if ((titleSearchPlaceStart == null || titleSearchPlaceStart.length() == 0) && ((titleSearchPlaceEnd = getCalculateRouteStoreRequestViewModel().getTitleSearchPlaceEnd()) == null || titleSearchPlaceEnd.length() == 0)) {
            getLastLocation();
        } else {
            validationForShowDataInScreen();
        }
        googleMap.setInfoWindowAdapter(new GoogleMap.InfoWindowAdapter() { // from class: com.easytrip.user.ui.fragments.home.myroute.MyRouteFragment$onMapReady$1
            @Override // com.google.android.gms.maps.GoogleMap.InfoWindowAdapter
            public View getInfoContents(Marker marker) {
                Intrinsics.checkNotNullParameter(marker, "marker");
                return null;
            }

            @Override // com.google.android.gms.maps.GoogleMap.InfoWindowAdapter
            public View getInfoWindow(Marker marker) {
                Intrinsics.checkNotNullParameter(marker, "marker");
                if (marker.getTitle() == null) {
                    return null;
                }
                View inflate = LayoutInflater.from(MyRouteFragment.this.getContext()).inflate(R.layout.layout_title_marker_map, (ViewGroup) null, false);
                ((TextView) inflate.findViewById(R.id.tvTitleMarker)).setText(marker.getTitle());
                return inflate;
            }
        });
    }

    private final void getLastLocation() {
        if (checkPermissions()) {
            if (isLocationEnabled()) {
                FusedLocationProviderClient fusedLocationProviderClient = this.fusedLocationClient;
                if (fusedLocationProviderClient == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fusedLocationClient");
                    fusedLocationProviderClient = null;
                }
                fusedLocationProviderClient.getLastLocation().addOnCompleteListener(new OnCompleteListener() { // from class: com.easytrip.user.ui.fragments.home.myroute.MyRouteFragment$$ExternalSyntheticLambda0
                    @Override // com.google.android.gms.tasks.OnCompleteListener
                    public final void onComplete(Task task) {
                        MyRouteFragment.getLastLocation$lambda$1(MyRouteFragment.this, task);
                    }
                });
                return;
            }
            String string = getString(R.string.advice);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = getString(R.string.gps_inactivated);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            showConfirmTitleDialogWithCancelAction(string, string2, new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.myroute.MyRouteFragment$getLastLocation$2
                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    MyRouteFragment.this.startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                }
            }, new Function0<Unit>() { // from class: com.easytrip.user.ui.fragments.home.myroute.MyRouteFragment$getLastLocation$3
                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    MyRouteFragment.this.showLocationCDMXInMap(19.432558d, -99.13308d);
                }
            });
            return;
        }
        requestPermissions();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getLastLocation$lambda$1(MyRouteFragment this$0, Task task) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(task, "task");
        Location location = (Location) task.getResult();
        if (location == null) {
            this$0.requestNewLocationData();
            return;
        }
        this$0.longitude = location.getLongitude();
        double latitude = location.getLatitude();
        this$0.latitude = latitude;
        this$0.getAddressAndPostalCodeOfCurrentLocation(latitude, this$0.longitude);
        this$0.showMyLocationInMap(this$0.latitude, this$0.longitude);
    }

    private final void showMyLocationInMap(double latitude, double longitude) {
        GoogleMap googleMap = this.mMap;
        if (googleMap != null) {
            googleMap.setMyLocationEnabled(true);
        }
        GoogleMap googleMap2 = this.mMap;
        if (googleMap2 != null) {
            googleMap2.moveCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(latitude, longitude), 12.0f));
        }
    }

    private final void getAddressAndPostalCodeOfCurrentLocation(double latitude, double longitude) {
        try {
            Geocoder geocoder = this.geocoder;
            Intrinsics.checkNotNull(geocoder);
            List<Address> fromLocation = geocoder.getFromLocation(latitude, longitude, 1);
            Intrinsics.checkNotNull(fromLocation, "null cannot be cast to non-null type kotlin.collections.MutableList<android.location.Address?>");
            Address address = (Address) TypeIntrinsics.asMutableList(fromLocation).get(0);
            if (address != null) {
                address.getAddressLine(0);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showLocationCDMXInMap(double latitude, double longitude) {
        GoogleMap googleMap = this.mMap;
        if (googleMap != null) {
            googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(new LatLng(latitude, longitude), 10.0f));
        }
    }

    private final void requestNewLocationData() {
        LocationRequest locationRequest = new LocationRequest();
        locationRequest.setPriority(100);
        locationRequest.setInterval(5L);
        locationRequest.setFastestInterval(0L);
        locationRequest.setNumUpdates(1);
        FusedLocationProviderClient fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(requireContext());
        Intrinsics.checkNotNullExpressionValue(fusedLocationProviderClient, "getFusedLocationProviderClient(...)");
        this.fusedLocationClient = fusedLocationProviderClient;
        Looper myLooper = Looper.myLooper();
        if (myLooper != null) {
            FusedLocationProviderClient fusedLocationProviderClient2 = this.fusedLocationClient;
            if (fusedLocationProviderClient2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fusedLocationClient");
                fusedLocationProviderClient2 = null;
            }
            fusedLocationProviderClient2.requestLocationUpdates(locationRequest, this.mLocationCallback, myLooper);
        }
    }

    private final boolean checkPermissions() {
        return ActivityCompat.checkSelfPermission(requireContext(), LocationConstants.ANDROID_COARSE_LOCATION_PERMISSION_STRING) == 0 && ActivityCompat.checkSelfPermission(requireContext(), LocationConstants.ANDROID_FINE_LOCATION_PERMISSION_STRING) == 0;
    }

    private final void requestPermissions() {
        requestPermissions(new String[]{LocationConstants.ANDROID_COARSE_LOCATION_PERMISSION_STRING, LocationConstants.ANDROID_FINE_LOCATION_PERMISSION_STRING}, 1);
    }

    private final boolean isLocationEnabled() {
        Object systemService = requireActivity().getSystemService("location");
        LocationManager locationManager = systemService instanceof LocationManager ? (LocationManager) systemService : null;
        Intrinsics.checkNotNull(locationManager);
        return locationManager.isProviderEnabled("gps") || locationManager.isProviderEnabled("network");
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 1) {
            if (!(grantResults.length == 0) && grantResults[0] == 0) {
                getLastLocation();
            } else {
                if (getActivity() == null) {
                    return;
                }
                showLocationCDMXInMap(19.432558d, -99.13308d);
            }
        }
    }

    private final void setBottomSheetVisibility(boolean isVisible) {
        int i = isVisible ? 3 : 4;
        BottomSheetBehavior<ConstraintLayout> bottomSheetBehavior = this.bottomSheetBehavior;
        if (bottomSheetBehavior == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetBehavior");
            bottomSheetBehavior = null;
        }
        bottomSheetBehavior.setState(i);
    }

    private final void functionForBottomSheetCollapsedAndExpanded() {
        BottomSheetBehavior<ConstraintLayout> bottomSheetBehavior = this.bottomSheetBehavior;
        if (bottomSheetBehavior == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomSheetBehavior");
            bottomSheetBehavior = null;
        }
        bottomSheetBehavior.setBottomSheetCallback(new MyRouteFragment$functionForBottomSheetCollapsedAndExpanded$1(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showDataInfragment(CalculateRouteData calculateRouteData) {
        List<RoutesObject> routes;
        List<SectionsObject> sections;
        IndicationsMapAdapter indicationsMapAdapter;
        String str;
        if (calculateRouteData.getData() == null || (routes = calculateRouteData.getData().getRoutes()) == null || routes.isEmpty() || (sections = calculateRouteData.getData().getRoutes().get(0).getSections()) == null || sections.isEmpty()) {
            return;
        }
        List<SectionsObject> sections2 = calculateRouteData.getData().getRoutes().get(0).getSections();
        Intrinsics.checkNotNull(sections2);
        String polyline = sections2.get(0).getPolyline();
        if (polyline != null && polyline.length() != 0) {
            List<SectionsObject> sections3 = calculateRouteData.getData().getRoutes().get(0).getSections();
            Intrinsics.checkNotNull(sections3);
            String polyline2 = sections3.get(0).getPolyline();
            if (polyline2 != null) {
                showPolyline(polyline2);
            }
        }
        CasetasObject casetas = calculateRouteData.getData().getCasetas();
        FragmentMyRouteBinding fragmentMyRouteBinding = null;
        List<CasetasObjectInside> casetas2 = casetas != null ? casetas.getCasetas() : null;
        if (casetas2 != null && !casetas2.isEmpty()) {
            this.listCasetasAux = new ArrayList();
            CasetasObject casetas3 = calculateRouteData.getData().getCasetas();
            List<CasetasObjectInside> casetas4 = casetas3 != null ? casetas3.getCasetas() : null;
            Intrinsics.checkNotNull(casetas4);
            for (CasetasObjectInside casetasObjectInside : casetas4) {
                List<CasetasObjectInside> list = this.listCasetasAux;
                if (list == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("listCasetasAux");
                    list = null;
                }
                list.add(casetasObjectInside);
            }
            List<CasetasObjectInside> list2 = this.listCasetasAux;
            if (list2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listCasetasAux");
                list2 = null;
            }
            if (!list2.isEmpty()) {
                FragmentMyRouteBinding fragmentMyRouteBinding2 = this._binding;
                if (fragmentMyRouteBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentMyRouteBinding2 = null;
                }
                fragmentMyRouteBinding2.bottomSheet.tvTitleCruceCasetas.setVisibility(0);
                FragmentMyRouteBinding fragmentMyRouteBinding3 = this._binding;
                if (fragmentMyRouteBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentMyRouteBinding3 = null;
                }
                fragmentMyRouteBinding3.bottomSheet.clContainerListCasetas.setVisibility(0);
                FragmentMyRouteBinding fragmentMyRouteBinding4 = this._binding;
                if (fragmentMyRouteBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentMyRouteBinding4 = null;
                }
                TextView textView = fragmentMyRouteBinding4.bottomSheet.tvTotalCostCasetas;
                Double total = calculateRouteData.getData().getCasetas().getTotal();
                if (total == null || (str = ExtensionFunctionsKt.convertToMoneyFormat(total.doubleValue())) == null) {
                    str = "";
                }
                textView.setText(str);
                FragmentMyRouteBinding fragmentMyRouteBinding5 = this._binding;
                if (fragmentMyRouteBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentMyRouteBinding5 = null;
                }
                RecyclerView recyclerView = fragmentMyRouteBinding5.bottomSheet.rvCasetas;
                List<CasetasObjectInside> list3 = this.listCasetasAux;
                if (list3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("listCasetasAux");
                    list3 = null;
                }
                Context requireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                recyclerView.setAdapter(new CasetasMapAdapter(list3, requireContext));
                List<CasetasObjectInside> list4 = this.listCasetasAux;
                if (list4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("listCasetasAux");
                    list4 = null;
                }
                showPinCasetasInMap(list4);
            } else {
                FragmentMyRouteBinding fragmentMyRouteBinding6 = this._binding;
                if (fragmentMyRouteBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentMyRouteBinding6 = null;
                }
                fragmentMyRouteBinding6.bottomSheet.tvTitleCruceCasetas.setVisibility(8);
                FragmentMyRouteBinding fragmentMyRouteBinding7 = this._binding;
                if (fragmentMyRouteBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("_binding");
                    fragmentMyRouteBinding7 = null;
                }
                fragmentMyRouteBinding7.bottomSheet.clContainerListCasetas.setVisibility(8);
            }
        } else {
            FragmentMyRouteBinding fragmentMyRouteBinding8 = this._binding;
            if (fragmentMyRouteBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentMyRouteBinding8 = null;
            }
            fragmentMyRouteBinding8.bottomSheet.tvTitleCruceCasetas.setVisibility(8);
            FragmentMyRouteBinding fragmentMyRouteBinding9 = this._binding;
            if (fragmentMyRouteBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentMyRouteBinding9 = null;
            }
            fragmentMyRouteBinding9.bottomSheet.clContainerListCasetas.setVisibility(8);
        }
        List<SectionsObject> sections4 = calculateRouteData.getData().getRoutes().get(0).getSections();
        Intrinsics.checkNotNull(sections4);
        List<ActionsObject> actions = sections4.get(0).getActions();
        if (actions != null && !actions.isEmpty()) {
            FragmentMyRouteBinding fragmentMyRouteBinding10 = this._binding;
            if (fragmentMyRouteBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentMyRouteBinding10 = null;
            }
            fragmentMyRouteBinding10.bottomSheet.tvTitleIndicaciones.setVisibility(0);
            FragmentMyRouteBinding fragmentMyRouteBinding11 = this._binding;
            if (fragmentMyRouteBinding11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentMyRouteBinding11 = null;
            }
            fragmentMyRouteBinding11.bottomSheet.clContainerListIndicaciones.setVisibility(0);
            FragmentMyRouteBinding fragmentMyRouteBinding12 = this._binding;
            if (fragmentMyRouteBinding12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentMyRouteBinding12 = null;
            }
            RecyclerView recyclerView2 = fragmentMyRouteBinding12.bottomSheet.rvIndicaciones;
            List<SectionsObject> sections5 = calculateRouteData.getData().getRoutes().get(0).getSections();
            Intrinsics.checkNotNull(sections5);
            List<ActionsObject> actions2 = sections5.get(0).getActions();
            if (actions2 != null) {
                Context requireContext2 = requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext2, "requireContext(...)");
                indicationsMapAdapter = new IndicationsMapAdapter(actions2, requireContext2);
            } else {
                indicationsMapAdapter = null;
            }
            recyclerView2.setAdapter(indicationsMapAdapter);
        } else {
            FragmentMyRouteBinding fragmentMyRouteBinding13 = this._binding;
            if (fragmentMyRouteBinding13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentMyRouteBinding13 = null;
            }
            fragmentMyRouteBinding13.bottomSheet.tvTitleIndicaciones.setVisibility(8);
            FragmentMyRouteBinding fragmentMyRouteBinding14 = this._binding;
            if (fragmentMyRouteBinding14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentMyRouteBinding14 = null;
            }
            fragmentMyRouteBinding14.bottomSheet.clContainerListIndicaciones.setVisibility(8);
        }
        List<SectionsObject> sections6 = calculateRouteData.getData().getRoutes().get(0).getSections();
        Intrinsics.checkNotNull(sections6);
        List<ActionsObject> actions3 = sections6.get(0).getActions();
        if (actions3 != null && !actions3.isEmpty()) {
            List<SectionsObject> sections7 = calculateRouteData.getData().getRoutes().get(0).getSections();
            Intrinsics.checkNotNull(sections7);
            showPinIndicationsInMapActions(sections7.get(0).getActions());
        }
        List<SectionsObject> sections8 = calculateRouteData.getData().getRoutes().get(0).getSections();
        Intrinsics.checkNotNull(sections8);
        if (sections8.get(0).getTravelSummary() != null) {
            FragmentMyRouteBinding fragmentMyRouteBinding15 = this._binding;
            if (fragmentMyRouteBinding15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
                fragmentMyRouteBinding15 = null;
            }
            TextView textView2 = fragmentMyRouteBinding15.bottomSheet.tvTotalDistance;
            List<SectionsObject> sections9 = calculateRouteData.getData().getRoutes().get(0).getSections();
            Intrinsics.checkNotNull(sections9);
            TravelSummaryObject travelSummary = sections9.get(0).getTravelSummary();
            Intrinsics.checkNotNull(travelSummary);
            textView2.setText(travelSummary.getLength());
            FragmentMyRouteBinding fragmentMyRouteBinding16 = this._binding;
            if (fragmentMyRouteBinding16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("_binding");
            } else {
                fragmentMyRouteBinding = fragmentMyRouteBinding16;
            }
            TextView textView3 = fragmentMyRouteBinding.bottomSheet.tvTripTime;
            List<SectionsObject> sections10 = calculateRouteData.getData().getRoutes().get(0).getSections();
            Intrinsics.checkNotNull(sections10);
            TravelSummaryObject travelSummary2 = sections10.get(0).getTravelSummary();
            Intrinsics.checkNotNull(travelSummary2);
            textView3.setText(travelSummary2.getDuration());
        }
    }

    private final void showPinIndicationsInMapActions(List<ActionsObject> actionsList) {
        Double lat;
        LatLng latLng;
        MarkerOptions icon;
        GoogleMap googleMap;
        Double lat2;
        MarkerOptions icon2;
        GoogleMap googleMap2;
        Double lat3;
        GoogleMap googleMap3;
        Intrinsics.checkNotNull(actionsList);
        for (ActionsObject actionsObject : actionsList) {
            String action = actionsObject.getAction();
            if (Intrinsics.areEqual(action, getString(R.string.depart))) {
                PositionObject position = actionsObject.getPosition();
                if (position != null && (lat = position.getLat()) != null) {
                    double doubleValue = lat.doubleValue();
                    Double lng = actionsObject.getPosition().getLng();
                    latLng = lng != null ? new LatLng(doubleValue, lng.doubleValue()) : null;
                    if (latLng != null && (icon = new MarkerOptions().position(latLng).draggable(false).title(actionsObject.getInstruction()).icon(BitmapDescriptorFactory.fromResource(R.drawable.ic_icon_car_map_new))) != null && (googleMap = this.mMap) != null) {
                        googleMap.addMarker(icon);
                    }
                }
            } else if (Intrinsics.areEqual(action, getString(R.string.arrive))) {
                PositionObject position2 = actionsObject.getPosition();
                if (position2 != null && (lat2 = position2.getLat()) != null) {
                    double doubleValue2 = lat2.doubleValue();
                    Double lng2 = actionsObject.getPosition().getLng();
                    latLng = lng2 != null ? new LatLng(doubleValue2, lng2.doubleValue()) : null;
                    if (latLng != null && (icon2 = new MarkerOptions().position(latLng).draggable(false).title(actionsObject.getInstruction()).icon(BitmapDescriptorFactory.fromResource(R.drawable.ic_icon_goal_new))) != null && (googleMap2 = this.mMap) != null) {
                        googleMap2.addMarker(icon2);
                    }
                }
            } else {
                PositionObject position3 = actionsObject.getPosition();
                if (position3 != null && (lat3 = position3.getLat()) != null) {
                    double doubleValue3 = lat3.doubleValue();
                    Double lng3 = actionsObject.getPosition().getLng();
                    latLng = lng3 != null ? new LatLng(doubleValue3, lng3.doubleValue()) : null;
                    if (latLng != null) {
                        MarkerOptions title = new MarkerOptions().position(latLng).draggable(false).title(actionsObject.getInstruction());
                        EasytripUtils.Companion companion = EasytripUtils.INSTANCE;
                        Context requireContext = requireContext();
                        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                        MarkerOptions icon3 = title.icon(companion.bitmapDescriptorFromVector(requireContext, R.drawable.ic_icon_indication_map_blue_border_white));
                        if (icon3 != null && (googleMap3 = this.mMap) != null) {
                            googleMap3.addMarker(icon3);
                        }
                    }
                }
            }
        }
    }

    private final void showPolyline(String polyline) {
        List<PolylineEncoderDecoder.LatLngZ> decode = PolylineEncoderDecoder.decode(polyline);
        ArrayList arrayList = new ArrayList();
        for (PolylineEncoderDecoder.LatLngZ latLngZ : decode) {
            arrayList.add(new LatLng(latLngZ.lat, latLngZ.lng));
        }
        List<LatLng> decode2 = PolyUtil.decode(PolyUtil.encode(arrayList));
        GoogleMap googleMap = this.mMap;
        if (googleMap != null) {
            googleMap.addPolyline(new PolylineOptions().addAll(decode2).color(-65536));
        }
        LatLngBounds.Builder builder = new LatLngBounds.Builder();
        builder.include(new LatLng(((LatLng) arrayList.get(0)).latitude, ((LatLng) arrayList.get(0)).longitude));
        builder.include(new LatLng(((LatLng) arrayList.get(arrayList.size() - 1)).latitude, ((LatLng) arrayList.get(arrayList.size() - 1)).longitude));
        LatLngBounds build = builder.build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        GoogleMap googleMap2 = this.mMap;
        if (googleMap2 != null) {
            googleMap2.moveCamera(CameraUpdateFactory.newLatLngBounds(build, 200));
        }
    }

    private final void showPinCasetasInMap(List<CasetasObjectInside> listCasetasAux) {
        int size = listCasetasAux.size();
        for (int i = 0; i < size; i++) {
            if (!Intrinsics.areEqual(listCasetasAux.get(i).getLatitud(), 0.0d) && !Intrinsics.areEqual(listCasetasAux.get(i).getLongitud(), 0.0d)) {
                Double latitud = listCasetasAux.get(i).getLatitud();
                Intrinsics.checkNotNull(latitud);
                double doubleValue = latitud.doubleValue();
                Double longitud = listCasetasAux.get(i).getLongitud();
                Intrinsics.checkNotNull(longitud);
                LatLng latLng = new LatLng(doubleValue, longitud.doubleValue());
                GoogleMap googleMap = this.mMap;
                if (googleMap != null) {
                    MarkerOptions title = new MarkerOptions().position(latLng).draggable(false).title(listCasetasAux.get(i).getDescription());
                    EasytripUtils.Companion companion = EasytripUtils.INSTANCE;
                    Context requireContext = requireContext();
                    Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                    googleMap.addMarker(title.icon(companion.bitmapDescriptorFromVector(requireContext, R.drawable.ic_icon_arrive_map)));
                }
            }
        }
    }

    public MyRouteFragment() {
        final MyRouteFragment myRouteFragment = this;
        final Function0 function0 = null;
        this.calculateRouteStoreRequestViewModel = FragmentViewModelLazyKt.createViewModelLazy(myRouteFragment, Reflection.getOrCreateKotlinClass(CalculateRouteStoreRequestViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myroute.MyRouteFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return Fragment.this.requireActivity().getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myroute.MyRouteFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function02 = Function0.this;
                return (function02 == null || (creationExtras = (CreationExtras) function02.invoke()) == null) ? myRouteFragment.requireActivity().getDefaultViewModelCreationExtras() : creationExtras;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myroute.MyRouteFragment$calculateRouteStoreRequestViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = MyRouteFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                return new CalculateRouteStoreRequestViewModelFactory(new TokenManager(requireContext));
            }
        });
        this.calculateRouteViewModel = FragmentViewModelLazyKt.createViewModelLazy(myRouteFragment, Reflection.getOrCreateKotlinClass(CalculateRouteViewModel.class), new Function0<ViewModelStore>() { // from class: com.easytrip.user.ui.fragments.home.myroute.MyRouteFragment$special$$inlined$activityViewModels$default$4
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return Fragment.this.requireActivity().getViewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: com.easytrip.user.ui.fragments.home.myroute.MyRouteFragment$special$$inlined$activityViewModels$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function02 = Function0.this;
                return (function02 == null || (creationExtras = (CreationExtras) function02.invoke()) == null) ? myRouteFragment.requireActivity().getDefaultViewModelCreationExtras() : creationExtras;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.easytrip.user.ui.fragments.home.myroute.MyRouteFragment$calculateRouteViewModel$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Context requireContext = MyRouteFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                TokenManager tokenManager = new TokenManager(requireContext);
                Context requireContext2 = MyRouteFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext2, "requireContext(...)");
                return new CalculateRouteViewModelFactory(tokenManager, new ReviewAppManager(requireContext2));
            }
        });
    }
}
