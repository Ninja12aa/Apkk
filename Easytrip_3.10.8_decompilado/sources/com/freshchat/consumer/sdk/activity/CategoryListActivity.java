package com.freshchat.consumer.sdk.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewStub;
import android.widget.ProgressBar;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.freshchat.consumer.sdk.FaqOptions;
import com.freshchat.consumer.sdk.Freshchat;
import com.freshchat.consumer.sdk.R;
import com.freshchat.consumer.sdk.a.b;
import com.freshchat.consumer.sdk.beans.Category;
import com.freshchat.consumer.sdk.service.d.b;
import com.freshchat.consumer.sdk.service.e.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class CategoryListActivity extends b {
    private String M;
    private View Q;
    private View S;
    private RecyclerView af;
    private com.freshchat.consumer.sdk.a.b<Category> ag;
    private boolean ai;
    private ProgressBar am;
    private String[] lE;
    private RecyclerView.LayoutManager mLayoutManager;
    private List<Category> ah = new ArrayList();
    private FaqOptions g = new FaqOptions();
    b.a aj = new b.a() { // from class: com.freshchat.consumer.sdk.activity.CategoryListActivity.1
        @Override // com.freshchat.consumer.sdk.a.b.a
        public void a(View view, int i) {
            Category category = (Category) CategoryListActivity.this.ah.get(i);
            CategoryListActivity.this.r().a(category.getId(), category.getTitle(), CategoryListActivity.this.lE);
        }
    };
    View.OnClickListener ac = new View.OnClickListener() { // from class: com.freshchat.consumer.sdk.activity.CategoryListActivity.2
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CategoryListActivity.this.r().aE();
            new com.freshchat.consumer.sdk.service.d.b(CategoryListActivity.this.getApplicationContext(), b.a.channels_launch).g("source", "contact_us").dB();
        }
    };
    LoaderManager.LoaderCallbacks<List<Category>> ak = new LoaderManager.LoaderCallbacks<List<Category>>() { // from class: com.freshchat.consumer.sdk.activity.CategoryListActivity.3
        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<List<Category>> loader, List<Category> list) {
            if (CategoryListActivity.this.ai && com.freshchat.consumer.sdk.j.k.b(list) == 0) {
                CategoryListActivity.this.finish();
                com.freshchat.consumer.sdk.b.i.a(CategoryListActivity.this.getContext(), R.string.freshchat_faqs_reload_and_redirect);
                Freshchat.showFAQs(CategoryListActivity.this.getContext(), CategoryListActivity.this.g);
            } else {
                CategoryListActivity.this.ah.clear();
                CategoryListActivity.this.ah.addAll(list);
                CategoryListActivity.this.x();
                CategoryListActivity.this.B().setAdapter(CategoryListActivity.this.ag);
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<List<Category>> onCreateLoader(int i, Bundle bundle) {
            return (bundle == null || !com.freshchat.consumer.sdk.j.k.a(bundle.getStringArrayList("TAGS"))) ? new com.freshchat.consumer.sdk.g.f(CategoryListActivity.this.getApplicationContext()) : new com.freshchat.consumer.sdk.g.f(CategoryListActivity.this.getApplicationContext(), bundle.getStringArrayList("TAGS"));
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<List<Category>> loader) {
            CategoryListActivity.this.ah.clear();
            CategoryListActivity.this.ag.notifyDataSetChanged();
        }
    };

    private void A() {
        com.freshchat.consumer.sdk.b.i.c(this.am);
    }

    private void E() {
        Bundle bundle = new Bundle();
        if (this.ai) {
            bundle.putStringArrayList("TAGS", new ArrayList<>(this.g.getTags()));
        }
        getSupportLoaderManager().restartLoader(0, bundle, this.ak);
    }

    private void a(Intent intent) {
        if (intent == null) {
            return;
        }
        FaqOptions d = com.freshchat.consumer.sdk.j.u.d(intent.getExtras());
        this.g = d;
        this.M = com.freshchat.consumer.sdk.j.as.a(d.getFilteredViewTitle()) ? this.g.getFilteredViewTitle() : getString(R.string.freshchat_activity_title_category_list);
        if (com.freshchat.consumer.sdk.j.k.a(this.g.getTags())) {
            this.ai = true;
        }
        this.lE = intent.getStringArrayExtra("INPUT_TAGS");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ArrayList<String> e(List<Category> list) {
        ArrayList<String> arrayList = new ArrayList<>();
        if (com.freshchat.consumer.sdk.j.k.isEmpty(list)) {
            return arrayList;
        }
        Iterator<Category> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getId());
        }
        return arrayList;
    }

    private synchronized void eA() {
        A();
        com.freshchat.consumer.sdk.b.i.c(B());
        com.freshchat.consumer.sdk.b.i.b(getEmptyView());
    }

    private void ez() {
        z();
        com.freshchat.consumer.sdk.b.i.c(B());
        com.freshchat.consumer.sdk.b.i.c(getEmptyView());
        boolean aS = com.freshchat.consumer.sdk.j.al.aS(getContext());
        boolean isEmpty = com.freshchat.consumer.sdk.j.as.isEmpty(com.freshchat.consumer.sdk.b.e.i(getApplicationContext()).br());
        if (!aS && isEmpty) {
            eA();
            com.freshchat.consumer.sdk.b.i.a(getContext(), R.string.freshchat_error_message_not_connected_to_internet);
        }
        if (isEmpty) {
            return;
        }
        E();
    }

    private void gD() {
        com.freshchat.consumer.sdk.j.be.eC().gx().execute(new j(this));
    }

    private int getColumnCount() {
        return Math.round(com.freshchat.consumer.sdk.j.af.i(this, com.freshchat.consumer.sdk.j.p.ar(this)) / (com.freshchat.consumer.sdk.j.p.a(getApplicationContext(), getWindowManager()) ? 200 : 150));
    }

    private View getEmptyView() {
        if (this.Q == null) {
            this.Q = findViewById(R.id.empty);
        }
        return this.Q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.freshchat.consumer.sdk.j.v r() {
        return com.freshchat.consumer.sdk.j.aa.a(getContext(), this.g);
    }

    private void u() {
        View findViewById;
        if (this.g.shouldShowContactUsOnFaqScreens()) {
            ViewStub viewStub = (ViewStub) findViewById(R.id.freshchat_contact_us_stub);
            viewStub.setInflatedId(R.id.freshchat_contact_us_group);
            viewStub.setLayoutResource(R.layout.freshchat_partial_start_conversation_frame);
            this.am = (ProgressBar) findViewById(R.id.freshchat_activity_category_list_progressbar);
            if (!this.g.shouldShowContactUsOnAppBar()) {
                View inflate = viewStub.inflate();
                this.S = inflate;
                if (inflate != null && (findViewById = inflate.findViewById(R.id.freshchat_contact_us_btn)) != null) {
                    findViewById.setOnClickListener(this.ac);
                }
            }
        }
        this.mLayoutManager = this.g.shouldShowFaqCategoriesAsGrid() ? new GridLayoutManager(this, getColumnCount()) : new LinearLayoutManager(this);
        B().setLayoutManager(this.mLayoutManager);
        this.ag = new com.freshchat.consumer.sdk.a.b<>(this, this.ah, this.g.shouldShowFaqCategoriesAsGrid(), this.aj);
        B().setAdapter(this.ag);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void x() {
        if (com.freshchat.consumer.sdk.j.k.isEmpty(this.ah)) {
            eA();
        } else {
            A();
            com.freshchat.consumer.sdk.b.i.b(B());
            com.freshchat.consumer.sdk.b.i.c(getEmptyView());
        }
    }

    private void z() {
        com.freshchat.consumer.sdk.b.i.b(this.am);
    }

    public RecyclerView B() {
        if (this.af == null) {
            this.af = (RecyclerView) findViewById(R.id.freshchat_activity_category_list_recycler_view);
        }
        return this.af;
    }

    @Override // com.freshchat.consumer.sdk.activity.b
    public void a(Context context, Intent intent) {
        if ("com.freshchat.consumer.sdk.actions.SolutionsUpdated".equals(intent.getAction())) {
            E();
        }
    }

    @Override // com.freshchat.consumer.sdk.activity.b
    public String[] a() {
        return new String[]{"com.freshchat.consumer.sdk.actions.SolutionsUpdated", "com.freshchat.consumer.sdk.actions.TokenWaitTimeout", "com.freshchat.consumer.sdk.actions.FAQApiVersionChanged"};
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.freshchat.consumer.sdk.activity.a, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.freshchat_activity_category_list);
        a(getIntent());
        e(this.M);
        C();
        u();
        ez();
        if (com.freshchat.consumer.sdk.j.al.aS(getContext())) {
            com.freshchat.consumer.sdk.j.b.a(getApplicationContext(), f.a.NORMAL);
        }
        new com.freshchat.consumer.sdk.service.d.b(getApplicationContext(), b.a.faqs_launch).dB();
        com.freshchat.consumer.sdk.j.bg.c(getContext(), this.lE);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.freshchat_categories_list, menu);
        menu.findItem(R.id.freshchat_categories_menu_item_contact_us).setVisible(this.g.shouldShowContactUsOnFaqScreens() && this.g.shouldShowContactUsOnAppBar());
        return true;
    }

    @Override // com.freshchat.consumer.sdk.activity.a, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.freshchat_categories_menu_item_search_solutions) {
            if (menuItem.getItemId() != R.id.freshchat_categories_menu_item_contact_us) {
                return super.onOptionsItemSelected(menuItem);
            }
            r().aE();
            return true;
        }
        if (this.ai) {
            gD();
        } else {
            r().e(this.lE);
        }
        new com.freshchat.consumer.sdk.service.d.b(getApplicationContext(), b.a.faq_search_launch).g("source", "category_list").dB();
        return true;
    }
}
