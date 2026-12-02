package company.codeman.efectivale.navigations.home.mycardsfragment.promociones;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import company.codeman.efectivale.R;
import company.codeman.efectivale.navigations.home.mycardsfragment.adapter.PromocionesAdapter;
import company.codeman.efectivale.navigations.home.mycardsfragment.beans.DataCards;
import company.codeman.efectivale.navigations.home.mycardsfragment.beans.Promociones;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class AllPromotionsFragment extends Fragment implements PromocionesAdapter.OnPromocionClickListener {
    private List<Promociones> allPromotionsList;
    private Promociones currentPromo;
    private DataCards dataCard;

    @BindView
    RecyclerView rvAllPromotions;

    private void loadPromotionsFromModel() {
        try {
            DataCards dataCards = AllPromotionsModel.getInstance().getDataCards();
            this.dataCard = dataCards;
            if (dataCards != null && dataCards.getPromociones() != null) {
                List<Promociones> promociones = this.dataCard.getPromociones();
                this.allPromotionsList.clear();
                this.allPromotionsList.addAll(promociones);
                RecyclerView.g adapter = this.rvAllPromotions.getAdapter();
                if (adapter instanceof PromocionesAdapter) {
                    ((PromocionesAdapter) adapter).updateList(promociones);
                }
            }
        } catch (Exception e6) {
            Log.e("Promos", "Error al cargar promociones", e6);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_all_promotions, viewGroup, false);
        if (this.allPromotionsList == null) {
            this.allPromotionsList = new ArrayList();
        }
        ButterKnife.b(this, inflate);
        this.rvAllPromotions.setLayoutManager(new LinearLayoutManager(getContext()));
        this.rvAllPromotions.setAdapter(new PromocionesAdapter(this.allPromotionsList, this));
        return inflate;
    }

    @Override // company.codeman.efectivale.navigations.home.mycardsfragment.adapter.PromocionesAdapter.OnPromocionClickListener
    public void onPromocionClick(String str, int i6) {
        if (str != null && !str.isEmpty()) {
            try {
                this.currentPromo = this.allPromotionsList.get(i6);
                ((AllPromotionsActivity) getActivity()).logPromotionClick(this.currentPromo.getIdpromocion() + "", this.currentPromo.getNombreimagen());
                startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
            } catch (ActivityNotFoundException unused) {
                Toast.makeText(getContext(), "No se pudo abrir el enlace.", 0).show();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (this.allPromotionsList.isEmpty()) {
            loadPromotionsFromModel();
        }
    }
}
