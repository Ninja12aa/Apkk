package company.codeman.efectivale.navigations.home.mycardsfragment.efectimaps;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.graphics.drawable.ColorDrawable;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.activity.result.ActivityResultCallback;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import butterknife.BindView;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.base.BaseFragmentMVP;
import company.codeman.efectivale.connection.beans.ErrorResponseEnum;
import company.codeman.efectivale.connection.interactors.beans.responses.GetLocationStationsResponse;
import company.codeman.efectivale.navigations.home.mycardsfragment.beans.DataCards;
import company.codeman.efectivale.navigations.home.mycardsfragment.beans.Station;
import company.codeman.efectivale.ui.EfectivaleButton;
import company.codeman.efectivale.ui.EfectivaleTextView;
import company.codeman.efectivale.utils.CustomDialogs.SelectTravelDialogFragment;
import company.codeman.efectivale.utils.DialogBuilder;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class EfectiMapsFragment extends BaseFragmentMVP<EfectiMapsModel, EfectiMapsView, EfectiMapsPresenter> implements OnMapReadyCallback, GoogleApiClient.OnConnectionFailedListener, LocationListener, GoogleMap.OnMarkerClickListener, GoogleMap.OnMapClickListener, GoogleMap.OnCameraChangeListener, EfectiMapsView {

    @BindView
    EfectivaleButton btnSearchArea;

    @BindView
    EfectivaleButton btnWithBoth;

    @BindView
    EfectivaleButton btnWithTag;
    private DataCards dataCards;
    private Location destinationLocation;

    @BindView
    ImageView imGoTo;
    private double latitude;

    @BindView
    LinearLayout llEfectitagArea;

    @BindView
    LinearLayout llGoTo;

    @BindView
    LinearLayout llSearchArea;
    private Location locationCenterPosition;
    private LocationManager locationManager;
    private double longitude;
    private GoogleMap map;
    private MapView mapView;
    private Location myLocation;
    private ProgressDialog progressDialog;

    @BindView
    EfectivaleTextView tvAddress;

    @BindView
    EfectivaleTextView tvDistance;

    @BindView
    EfectivaleTextView tvName;

    @BindView
    EfectivaleTextView tvType;
    private HashMap<Integer, Boolean> hashMapMarkers = new HashMap<>();
    private boolean isVisibleSearch = false;
    private final androidx.activity.result.a requestPermissionLauncher = registerForActivityResult(new b.c(), new ActivityResultCallback() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.efectimaps.b
        @Override // androidx.activity.result.ActivityResultCallback
        public final void a(Object obj) {
            EfectiMapsFragment.this.lambda$new$0((Boolean) obj);
        }
    });
    private View.OnClickListener onClickListener = new View.OnClickListener() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.efectimaps.c
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            EfectiMapsFragment.this.lambda$new$2(view);
        }
    };

    private String calculeDistance(Location location, Location location2) {
        double distanceTo = location2.distanceTo(location) / 1000.0f;
        if (distanceTo >= 1.0d) {
            return String.format(getString(R.string.format_distance_km), Double.valueOf(distanceTo));
        }
        return String.format(getString(R.string.format_distance_m), Float.valueOf(location2.distanceTo(location)));
    }

    private void changePositionButtonMyLocation(MapView mapView) {
        View findViewById = mapView.findViewById(Integer.parseInt("1"));
        if (findViewById == null) {
            Log.e("MAP_ERROR", "No se encontró la vista interna con ID 1.");
            return;
        }
        Object parent = findViewById.getParent();
        if (!(parent instanceof View)) {
            Log.e("MAP_ERROR", "El padre de la vista interna no es una View válida.");
            return;
        }
        View findViewById2 = ((View) parent).findViewById(Integer.parseInt("2"));
        if (findViewById2 == null) {
            Log.e("MAP_ERROR", "No se encontró el botón de ubicación con ID 2.");
            return;
        }
        try {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) findViewById2.getLayoutParams();
            layoutParams.addRule(10, 0);
            layoutParams.addRule(12, -1);
            layoutParams.setMargins(0, 0, 30, 30);
        } catch (Exception e6) {
            Log.e("MAP_ERROR", "Error al aplicar LayoutParams al botón: " + e6.getMessage());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void ejecutarCargaEstaciones() {
        String valueOf = String.valueOf(this.latitude);
        String valueOf2 = String.valueOf(this.longitude);
        if (this.dataCards.getCardType() != 4 && this.dataCards.getCardType() != 6) {
            int i6 = 2;
            if (this.dataCards.getCardType() == 2) {
                this.llEfectitagArea.setVisibility(0);
            }
            if (this.dataCards.getCardType() != 8) {
                i6 = 1;
            }
            ((EfectiMapsPresenter) getPresenter()).getLocationStations(valueOf, valueOf2, this.dataCards.getIdCard(), i6);
            return;
        }
        this.llEfectitagArea.setVisibility(8);
        ((EfectiMapsPresenter) getPresenter()).getLocationPantryStations(valueOf, valueOf2);
    }

    private void goToMyLocation() {
        this.map.e(n2.b.a(new LatLng(this.latitude, this.longitude)));
        this.map.b(n2.b.b(15.0f), 2100, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void handleSearchArea(int i6) {
        if (this.llGoTo.getVisibility() == 0) {
            this.llGoTo.setVisibility(8);
        }
        this.llSearchArea.setVisibility(8);
        String valueOf = String.valueOf(this.locationCenterPosition.getLatitude());
        String valueOf2 = String.valueOf(this.locationCenterPosition.getLongitude());
        if (this.dataCards.getCardType() != 4 && this.dataCards.getCardType() != 6) {
            ((EfectiMapsPresenter) getPresenter()).getLocationStations(valueOf, valueOf2, this.dataCards.getIdCard(), i6);
        } else {
            ((EfectiMapsPresenter) getPresenter()).getLocationPantryStations(valueOf, valueOf2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void handleTagSelection(EfectivaleButton efectivaleButton, EfectivaleButton efectivaleButton2, int i6) {
        if (((ColorDrawable) efectivaleButton.getBackground()).getColor() != getResources().getColor(R.color.lipstick_red)) {
            this.map.c();
            this.llSearchArea.setVisibility(8);
            efectivaleButton2.setBackgroundColor(getResources().getColor(R.color.white));
            efectivaleButton2.setTextColor(getResources().getColor(R.color.black));
            efectivaleButton.setBackgroundColor(getResources().getColor(R.color.lipstick_red));
            efectivaleButton.setTextColor(getResources().getColor(R.color.white));
            ((EfectiMapsPresenter) getPresenter()).getLocationStations(String.valueOf(this.locationCenterPosition.getLatitude()), String.valueOf(this.locationCenterPosition.getLongitude()), this.dataCards.getIdCard(), i6);
        }
    }

    private boolean interationHasMap(HashMap<Integer, Boolean> hashMap, int i6) {
        boolean z6 = false;
        if (hashMap != null) {
            for (Map.Entry<Integer, Boolean> entry : hashMap.entrySet()) {
                if (entry.getKey().intValue() == i6 && entry.getValue().booleanValue()) {
                    z6 = true;
                }
            }
        }
        return z6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(Boolean bool) {
        GoogleMap googleMap;
        if (bool.booleanValue() && (googleMap = this.map) != null) {
            onMapReady(googleMap);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$2(View view) {
        int i6;
        if (this.dataCards != null && this.locationCenterPosition != null) {
            int color = ((ColorDrawable) this.btnWithBoth.getBackground()).getColor();
            int id = view.getId();
            if (this.dataCards.getCardType() != 2 ? this.dataCards.getCardType() == 8 : color != getResources().getColor(R.color.lipstick_red)) {
                i6 = 2;
            } else {
                i6 = 1;
            }
            if (id == R.id.img_station_go_to) {
                Location location = this.destinationLocation;
                if (location != null) {
                    SelectTravelDialogFragment.H(location).C(getFragmentManager(), "");
                    return;
                }
                return;
            }
            if (id == R.id.btn_search_area) {
                handleSearchArea(i6);
                return;
            } else if (id == R.id.btn_with_tag) {
                handleTagSelection(this.btnWithTag, this.btnWithBoth, 2);
                return;
            } else {
                if (id == R.id.btn_both_tag) {
                    handleTagSelection(this.btnWithBoth, this.btnWithTag, 1);
                    return;
                }
                return;
            }
        }
        Log.e("EfectiMaps", "Datos incompletos: dataCards o locationCenterPosition nulos");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startLocationUpdates$1(View view) {
        if (this.myLocation != null) {
            goToMyLocation();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void printMarkers() {
        ((ColorDrawable) this.btnWithBoth.getBackground()).getColor();
        if (((EfectiMapsPresenter) getPresenter()).getPresentationModel().getStations() != null) {
            this.map.c();
            for (Station station : ((EfectiMapsPresenter) getPresenter()).getPresentationModel().getStations()) {
                this.hashMapMarkers.put(Integer.valueOf(station.getIdStation()), Boolean.TRUE);
                p2.c a7 = this.map.a(new MarkerOptions().G0(new LatLng(station.getLatitude(), station.getLongitude())).H0(station.getName()));
                if (this.dataCards.getCardType() != 4 && this.dataCards.getCardType() != 6) {
                    if (station.getTag() == 2) {
                        if (this.dataCards.getCardType() == 8) {
                            a7.b(p2.b.a(2131231029));
                        } else if (((ColorDrawable) this.btnWithTag.getBackground()).getColor() == getResources().getColor(R.color.lipstick_red)) {
                            a7.b(p2.b.a(2131231029));
                        } else {
                            a7.b(p2.b.a(2131231027));
                        }
                    } else {
                        a7.b(p2.b.a(2131231027));
                    }
                } else {
                    a7.b(p2.b.a(2131231028));
                }
                a7.c(station);
            }
        }
    }

    @SuppressLint({"MissingPermission"})
    private void startLocationUpdates() {
        EfectiMapsFragment efectiMapsFragment;
        FloatingActionButton floatingActionButton;
        if (getActivity() != null) {
            LocationManager locationManager = (LocationManager) requireActivity().getSystemService("location");
            this.locationManager = locationManager;
            boolean isProviderEnabled = locationManager.isProviderEnabled("gps");
            boolean isProviderEnabled2 = this.locationManager.isProviderEnabled("network");
            if (isProviderEnabled) {
                efectiMapsFragment = this;
                this.locationManager.requestLocationUpdates("gps", 15000L, 500.0f, efectiMapsFragment);
            } else {
                efectiMapsFragment = this;
                if (isProviderEnabled2) {
                    efectiMapsFragment.locationManager.requestLocationUpdates("network", 15000L, 500.0f, efectiMapsFragment);
                    efectiMapsFragment = efectiMapsFragment;
                }
            }
            Location lastKnownLocation = efectiMapsFragment.locationManager.getLastKnownLocation("gps");
            efectiMapsFragment.myLocation = lastKnownLocation;
            if (lastKnownLocation == null && isProviderEnabled2) {
                efectiMapsFragment.myLocation = efectiMapsFragment.locationManager.getLastKnownLocation("network");
            }
            Location location = efectiMapsFragment.myLocation;
            if (location != null) {
                efectiMapsFragment.latitude = location.getLatitude();
                efectiMapsFragment.longitude = efectiMapsFragment.myLocation.getLongitude();
                goToMyLocation();
                ejecutarCargaEstaciones();
            }
            View view = getView();
            if (view != null && (floatingActionButton = (FloatingActionButton) view.findViewById(R.id.fab_my_location)) != null) {
                floatingActionButton.setOnClickListener(new View.OnClickListener() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.efectimaps.d
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        EfectiMapsFragment.this.lambda$startLocationUpdates$1(view2);
                    }
                });
            }
        }
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    protected int getFragmentLayout() {
        return R.layout.fragment_efectimaps;
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    protected String getTitle() {
        return "";
    }

    @Override // company.codeman.efectivale.base.BaseViewMVP
    public void hideLoading() {
        ProgressDialog progressDialog = this.progressDialog;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    public void initView(View view) {
        super.initView(view);
        if (getArguments() != null) {
            this.dataCards = (DataCards) getArguments().getParcelable("ARG_DATA_CARD_MANAGEMENT");
        } else if (getActivity().getIntent() != null) {
            this.dataCards = (DataCards) getActivity().getIntent().getParcelableExtra("ARG_DATA_CARD_MANAGEMENT");
        }
        this.llGoTo.setOnClickListener(this.onClickListener);
        this.imGoTo.setOnClickListener(this.onClickListener);
        this.btnSearchArea.setOnClickListener(this.onClickListener);
        this.btnWithTag.setOnClickListener(this.onClickListener);
        this.btnWithBoth.setOnClickListener(this.onClickListener);
    }

    @Override // com.google.android.gms.maps.GoogleMap.OnCameraChangeListener
    public void onCameraChange(CameraPosition cameraPosition) {
        LatLng latLng = cameraPosition.f7882b;
        Location location = new Location("locationCenterPosition");
        this.locationCenterPosition = location;
        location.setLatitude(latLng.f7919b);
        this.locationCenterPosition.setLongitude(latLng.f7920e);
        if (this.isVisibleSearch) {
            this.llSearchArea.setVisibility(0);
        }
        this.isVisibleSearch = true;
    }

    @Override // com.google.android.gms.common.api.internal.OnConnectionFailedListener
    public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
        DialogBuilder.a(connectionResult.u0(), getString(R.string.action_accept), getActivity(), false);
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        MapView mapView = (MapView) onCreateView.findViewById(R.id.mapView);
        this.mapView = mapView;
        if (mapView != null) {
            mapView.b(bundle);
            this.mapView.a(this);
        }
        return onCreateView;
    }

    @Override // io.appflate.droidmvp.DroidMVPFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.mapView.c();
    }

    @Override // company.codeman.efectivale.navigations.home.mycardsfragment.efectimaps.EfectiMapsView
    public void onGetLocationStationError(String str) {
        DialogBuilder.a(str, getString(R.string.action_accept), getActivity(), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // company.codeman.efectivale.navigations.home.mycardsfragment.efectimaps.EfectiMapsView
    public void onGetLocationStationSuccess(GetLocationStationsResponse getLocationStationsResponse) {
        if (getLocationStationsResponse.getCodeResponse() == 0 && getLocationStationsResponse.getData() != null) {
            ((EfectiMapsPresenter) getPresenter()).getPresentationModel().setStations(getLocationStationsResponse.getData().getStations());
            if (getLocationStationsResponse.getData().getStations() != null && getLocationStationsResponse.getData().getStations().size() > 0) {
                printMarkers();
                return;
            }
            return;
        }
        new company.codeman.efectivale.utils.a(getActivity(), ErrorResponseEnum.getErrorType(getLocationStationsResponse.getCodeResponse()), getLocationStationsResponse.getMessage());
    }

    @Override // android.location.LocationListener
    public void onLocationChanged(Location location) {
        this.latitude = location.getLatitude();
        this.longitude = location.getLongitude();
        this.myLocation = location;
        goToMyLocation();
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        this.mapView.d();
    }

    @Override // com.google.android.gms.maps.GoogleMap.OnMapClickListener
    public void onMapClick(LatLng latLng) {
        if (this.llGoTo.getVisibility() == 0) {
            this.llGoTo.setVisibility(8);
        }
        if (this.llSearchArea.getVisibility() == 0) {
            this.llSearchArea.setVisibility(8);
        }
        if (this.llEfectitagArea.getVisibility() == 4 && this.dataCards.getCardType() == 2) {
            this.llEfectitagArea.setVisibility(0);
        }
    }

    @Override // com.google.android.gms.maps.OnMapReadyCallback
    public void onMapReady(GoogleMap googleMap) {
        this.map = googleMap;
        googleMap.d().c(false);
        this.map.d().b(true);
        this.map.d().a(true);
        this.map.i(this);
        this.map.h(this);
        this.map.g(this);
        if (ContextCompat.a(requireContext(), "android.permission.ACCESS_FINE_LOCATION") == 0) {
            this.map.f(true);
            startLocationUpdates();
        } else {
            this.requestPermissionLauncher.a("android.permission.ACCESS_FINE_LOCATION");
        }
    }

    @Override // com.google.android.gms.maps.GoogleMap.OnMarkerClickListener
    public boolean onMarkerClick(p2.c cVar) {
        Location location;
        this.llGoTo.setVisibility(0);
        Station station = (Station) cVar.a();
        this.tvType.setVisibility(8);
        if (station != null) {
            this.tvName.setText(station.getName());
            this.tvAddress.setText(station.getAddress());
            Location location2 = new Location("location");
            this.destinationLocation = location2;
            location2.setLatitude(station.getLatitude());
            this.destinationLocation.setLongitude(station.getLongitude());
            Location location3 = this.destinationLocation;
            if (location3 != null && (location = this.myLocation) != null) {
                this.tvDistance.setText(calculeDistance(location, location3));
                this.llEfectitagArea.setVisibility(4);
                return true;
            }
            this.tvDistance.setVisibility(4);
            if (this.dataCards.getCardType() == 2) {
                this.llEfectitagArea.setVisibility(0);
                return true;
            }
            return true;
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        LocationManager locationManager = this.locationManager;
        if (locationManager != null) {
            locationManager.removeUpdates(this);
        }
        ProgressDialog progressDialog = this.progressDialog;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.mapView.e();
    }

    @Override // io.appflate.droidmvp.DroidMVPFragment
    protected void performFieldInjection() {
        EfectivaleApplication.b().inject(this);
    }

    @Override // company.codeman.efectivale.base.BaseViewMVP
    public void showLoading() {
        this.progressDialog = DialogBuilder.e(getString(R.string.loading_wait_moment), getActivity(), false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.appflate.droidmvp.DroidMVPFragment
    @NonNull
    public EfectiMapsModel createPresentationModel() {
        return new EfectiMapsModel();
    }

    @Override // android.location.LocationListener
    public void onProviderDisabled(String str) {
    }

    @Override // android.location.LocationListener
    public void onProviderEnabled(String str) {
    }

    @Override // android.location.LocationListener
    public void onStatusChanged(String str, int i6, Bundle bundle) {
    }
}
