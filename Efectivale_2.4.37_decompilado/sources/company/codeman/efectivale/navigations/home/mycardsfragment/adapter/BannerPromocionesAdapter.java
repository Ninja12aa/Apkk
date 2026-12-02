package company.codeman.efectivale.navigations.home.mycardsfragment.adapter;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.i;
import com.google.firebase.analytics.FirebaseAnalytics;
import company.codeman.efectivale.R;
import company.codeman.efectivale.navigations.home.mycardsfragment.adapter.PromocionesAdapter;
import company.codeman.efectivale.navigations.home.mycardsfragment.beans.Promociones;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class BannerPromocionesAdapter extends RecyclerView.g {
    private final OnPromocionClickListener listener;
    private FirebaseAnalytics mFirebaseAnalytics;
    private List<Promociones> promocionesList;
    private final String ubicacionClic = "banner_carrusel_principal";

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface OnPromocionClickListener {
        void onPromocionClick(String str, int i6);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class PromocionViewHolder extends RecyclerView.u {
        CardView cardView;
        ImageView imgPromocion;

        public PromocionViewHolder(@NonNull View view) {
            super(view);
            this.imgPromocion = (ImageView) view.findViewById(R.id.img_promocion);
            this.cardView = (CardView) view;
        }
    }

    public BannerPromocionesAdapter(List<Promociones> list, OnPromocionClickListener onPromocionClickListener, FirebaseAnalytics firebaseAnalytics) {
        this.promocionesList = list == null ? new ArrayList<>() : list;
        this.listener = onPromocionClickListener;
        this.mFirebaseAnalytics = firebaseAnalytics;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$0(Promociones promociones, int i6, View view) {
        if (this.listener != null) {
            this.listener.onPromocionClick(promociones.getUrl(), i6);
            if (this.mFirebaseAnalytics != null) {
                Bundle bundle = new Bundle();
                bundle.putString("item_id", promociones.getIdpromocion() + "");
                bundle.putString("item_name", promociones.getNombreimagen());
                bundle.putString("ubicacion_clic", "banner_carrusel_principal");
                this.mFirebaseAnalytics.a("select_content", bundle);
                Log.i("firebase registro", "Evento de promoción de banner registrado: " + promociones.getNombreimagen());
                return;
            }
            Log.e("firebase error", "mFirebaseAnalytics no fue inicializado correctamente.");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int getItemCount() {
        List<Promociones> list = this.promocionesList;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void updateList(List<Promociones> list) {
        this.promocionesList = list;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public void onBindViewHolder(@NonNull PromocionesAdapter.PromocionViewHolder promocionViewHolder, final int i6) {
        final Promociones promociones = this.promocionesList.get(i6);
        String imagen = promociones.getImagen();
        if (imagen != null && !imagen.isEmpty()) {
            if (!imagen.startsWith("http")) {
                imagen = "http://10.30.199.47:8080" + imagen;
            }
            ((i) Glide.t(promocionViewHolder.imgPromocion.getContext()).s(imagen).e(com.bumptech.glide.load.engine.f.f6249a)).p0(promocionViewHolder.imgPromocion);
        }
        Log.i("PromosAdapter", "Promo URL cargada: " + imagen);
        promocionViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.adapter.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BannerPromocionesAdapter.this.lambda$onBindViewHolder$0(promociones, i6, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    @NonNull
    public PromocionesAdapter.PromocionViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i6) {
        return new PromocionesAdapter.PromocionViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.fragment_promotion_item, viewGroup, false));
    }
}
