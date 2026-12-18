package v4;

import android.content.Context;
import b5.h;
import company.codeman.efectivale.base.BaseActivityMVP_MembersInjector;
import company.codeman.efectivale.base.BaseFragmentMVP_MembersInjector;
import company.codeman.efectivale.base.BasePresenterEmpty;
import company.codeman.efectivale.connection.entities.AccessEntity;
import company.codeman.efectivale.connection.entities.AdministrationEntity;
import company.codeman.efectivale.connection.entities.CardManagementEntity;
import company.codeman.efectivale.connection.entities.LocationEntity;
import company.codeman.efectivale.connection.entities.MovementsEntity;
import company.codeman.efectivale.injectors.ApplicationComponent;
import company.codeman.efectivale.injectors.components.ConnectionModule;
import company.codeman.efectivale.injectors.components.c;
import company.codeman.efectivale.injectors.components.d;
import company.codeman.efectivale.injectors.components.e;
import company.codeman.efectivale.injectors.components.f;
import company.codeman.efectivale.injectors.components.g;
import company.codeman.efectivale.injectors.components.i;
import company.codeman.efectivale.injectors.components.j;
import company.codeman.efectivale.injectors.components.k;
import company.codeman.efectivale.injectors.components.l;
import company.codeman.efectivale.injectors.components.m;
import company.codeman.efectivale.injectors.components.n;
import company.codeman.efectivale.injectors.components.o;
import company.codeman.efectivale.injectors.components.p;
import company.codeman.efectivale.injectors.components.q;
import company.codeman.efectivale.injectors.components.r;
import company.codeman.efectivale.injectors.components.s;
import company.codeman.efectivale.injectors.components.t;
import company.codeman.efectivale.navigations.access.AccessActivity;
import company.codeman.efectivale.navigations.access.login.LoginFragment;
import company.codeman.efectivale.navigations.access.loginadmin.LoginAdminFragment;
import company.codeman.efectivale.navigations.access.newpassword.NewPasswordFragment;
import company.codeman.efectivale.navigations.access.recoverpassword.RecoverPasswordFragment;
import company.codeman.efectivale.navigations.access.register.RegisterFragment;
import company.codeman.efectivale.navigations.home.ContactFragment;
import company.codeman.efectivale.navigations.home.HomeActivity;
import company.codeman.efectivale.navigations.home.HomePresenter;
import company.codeman.efectivale.navigations.home.MyProfile.ChangePassword.ChangePasswordActivity;
import company.codeman.efectivale.navigations.home.MyProfile.ChangePassword.ChangePasswordFragment;
import company.codeman.efectivale.navigations.home.MyProfile.ChangePassword.ChangePasswordPresenter;
import company.codeman.efectivale.navigations.home.MyProfile.MyProfileFragment;
import company.codeman.efectivale.navigations.home.MyProfile.MyProfilePresenter;
import company.codeman.efectivale.navigations.home.addnewcard.AddNewCardActivity;
import company.codeman.efectivale.navigations.home.addnewcard.AddNewCardFragment;
import company.codeman.efectivale.navigations.home.addnewcard.AddNewCardPresenter;
import company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsFragment;
import company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsPresenter;
import company.codeman.efectivale.navigations.home.administratorscards.cardadministration.CardAdministrationActivity;
import company.codeman.efectivale.navigations.home.administratorscards.cardadministration.CardAdministrationFragment;
import company.codeman.efectivale.navigations.home.administratorscards.cardbalanceasing.AdministratorCardsBalanceActivity;
import company.codeman.efectivale.navigations.home.administratorscards.cardbalanceasing.AdministratorCardsBalanceFragment;
import company.codeman.efectivale.navigations.home.administratorscards.cardrefundbalance.CardRefundBalanceFragment;
import company.codeman.efectivale.navigations.home.administratorscards.changecardparameters.ChangeCardParametersFragment;
import company.codeman.efectivale.navigations.home.administratorscards.home.HomeAdminPresenter;
import company.codeman.efectivale.navigations.home.administratorscards.lasttransactions.LastTransactionsFragment;
import company.codeman.efectivale.navigations.home.cardmanagement.CardBalanceFragment;
import company.codeman.efectivale.navigations.home.cardmanagement.CardManagementActivity;
import company.codeman.efectivale.navigations.home.cardmanagement.CardManagementFragment;
import company.codeman.efectivale.navigations.home.cardmanagement.CardManagementHeaderFragment;
import company.codeman.efectivale.navigations.home.cardmanagement.CardManagementPresenter;
import company.codeman.efectivale.navigations.home.cardmanagement.CardReplacementFragment;
import company.codeman.efectivale.navigations.home.mycardsfragment.MyCardFragment;
import company.codeman.efectivale.navigations.home.mycardsfragment.MyCardPresenter;
import company.codeman.efectivale.navigations.home.mycardsfragment.cvvmanagement.CvvManagementActivity;
import company.codeman.efectivale.navigations.home.mycardsfragment.cvvmanagement.VerCvvFragment;
import company.codeman.efectivale.navigations.home.mycardsfragment.cvvmanagement.VerCvvPresenter;
import company.codeman.efectivale.navigations.home.mycardsfragment.efectimaps.EfectiMapsActivity;
import company.codeman.efectivale.navigations.home.mycardsfragment.efectimaps.EfectiMapsFragment;
import company.codeman.efectivale.navigations.home.mycardsfragment.efectimaps.EfectiMapsPresenter;
import company.codeman.efectivale.navigations.home.mycardsfragment.promociones.AllPromotionsActivity;
import company.codeman.efectivale.navigations.home.mycardsfragment.promociones.AllPromotionsPresenter;
import company.codeman.efectivale.navigations.home.webviewgeneral.WebViewGeneralActivity;
import company.codeman.efectivale.navigations.home.webviewgeneral.WebViewGeneralFragment;
import company.codeman.efectivale.navigations.splash.SplashActivity;
import dagger.internal.Provider;
import t4.b1;
import t4.e2;
import t4.i0;
import t4.j2;
import t4.s1;
import t4.x1;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* renamed from: v4.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0171a implements ApplicationComponent {

        /* renamed from: a, reason: collision with root package name */
        private final o f15310a;

        /* renamed from: b, reason: collision with root package name */
        private final C0171a f15311b = this;

        /* renamed from: c, reason: collision with root package name */
        Provider f15312c;

        /* renamed from: d, reason: collision with root package name */
        Provider f15313d;

        /* renamed from: e, reason: collision with root package name */
        Provider f15314e;

        /* renamed from: f, reason: collision with root package name */
        Provider f15315f;

        /* renamed from: g, reason: collision with root package name */
        Provider f15316g;

        /* renamed from: h, reason: collision with root package name */
        Provider f15317h;

        /* renamed from: i, reason: collision with root package name */
        Provider f15318i;

        /* renamed from: j, reason: collision with root package name */
        Provider f15319j;

        /* renamed from: k, reason: collision with root package name */
        Provider f15320k;

        /* renamed from: l, reason: collision with root package name */
        Provider f15321l;

        /* renamed from: m, reason: collision with root package name */
        Provider f15322m;

        /* renamed from: n, reason: collision with root package name */
        Provider f15323n;

        /* renamed from: o, reason: collision with root package name */
        Provider f15324o;

        C0171a(company.codeman.efectivale.injectors.components.a aVar, ConnectionModule connectionModule, o oVar) {
            this.f15310a = oVar;
            l(aVar, connectionModule, oVar);
        }

        private CardReplacementFragment A(CardReplacementFragment cardReplacementFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(cardReplacementFragment, g());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(cardReplacementFragment, (h) this.f15320k.get());
            return cardReplacementFragment;
        }

        private ChangeCardParametersFragment B(ChangeCardParametersFragment changeCardParametersFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(changeCardParametersFragment, e());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(changeCardParametersFragment, (h) this.f15320k.get());
            return changeCardParametersFragment;
        }

        private ChangePasswordActivity C(ChangePasswordActivity changePasswordActivity) {
            BaseActivityMVP_MembersInjector.injectPresenter(changePasswordActivity, h());
            BaseActivityMVP_MembersInjector.injectPreferencesHelper(changePasswordActivity, (h) this.f15320k.get());
            return changePasswordActivity;
        }

        private ChangePasswordFragment D(ChangePasswordFragment changePasswordFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(changePasswordFragment, h());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(changePasswordFragment, (h) this.f15320k.get());
            return changePasswordFragment;
        }

        private ContactFragment E(ContactFragment contactFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(contactFragment, new BasePresenterEmpty());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(contactFragment, (h) this.f15320k.get());
            return contactFragment;
        }

        private CvvManagementActivity F(CvvManagementActivity cvvManagementActivity) {
            BaseActivityMVP_MembersInjector.injectPresenter(cvvManagementActivity, g0());
            BaseActivityMVP_MembersInjector.injectPreferencesHelper(cvvManagementActivity, (h) this.f15320k.get());
            return cvvManagementActivity;
        }

        private EfectiMapsActivity G(EfectiMapsActivity efectiMapsActivity) {
            BaseActivityMVP_MembersInjector.injectPresenter(efectiMapsActivity, new BasePresenterEmpty());
            BaseActivityMVP_MembersInjector.injectPreferencesHelper(efectiMapsActivity, (h) this.f15320k.get());
            return efectiMapsActivity;
        }

        private EfectiMapsFragment H(EfectiMapsFragment efectiMapsFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(efectiMapsFragment, i());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(efectiMapsFragment, (h) this.f15320k.get());
            return efectiMapsFragment;
        }

        private HomeActivity I(HomeActivity homeActivity) {
            BaseActivityMVP_MembersInjector.injectPresenter(homeActivity, k());
            BaseActivityMVP_MembersInjector.injectPreferencesHelper(homeActivity, (h) this.f15320k.get());
            return homeActivity;
        }

        private LastTransactionsFragment J(LastTransactionsFragment lastTransactionsFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(lastTransactionsFragment, e());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(lastTransactionsFragment, (h) this.f15320k.get());
            return lastTransactionsFragment;
        }

        private LoginAdminFragment K(LoginAdminFragment loginAdminFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(loginAdminFragment, W());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(loginAdminFragment, (h) this.f15320k.get());
            return loginAdminFragment;
        }

        private LoginFragment L(LoginFragment loginFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(loginFragment, X());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(loginFragment, (h) this.f15320k.get());
            return loginFragment;
        }

        private MyCardFragment M(MyCardFragment myCardFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(myCardFragment, Z());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(myCardFragment, (h) this.f15320k.get());
            return myCardFragment;
        }

        private MyProfileFragment N(MyProfileFragment myProfileFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(myProfileFragment, a0());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(myProfileFragment, (h) this.f15320k.get());
            return myProfileFragment;
        }

        private NewPasswordFragment O(NewPasswordFragment newPasswordFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(newPasswordFragment, b0());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(newPasswordFragment, (h) this.f15320k.get());
            return newPasswordFragment;
        }

        private RecoverPasswordFragment P(RecoverPasswordFragment recoverPasswordFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(recoverPasswordFragment, c0());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(recoverPasswordFragment, (h) this.f15320k.get());
            return recoverPasswordFragment;
        }

        private RegisterFragment Q(RegisterFragment registerFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(registerFragment, d0());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(registerFragment, (h) this.f15320k.get());
            return registerFragment;
        }

        private SplashActivity R(SplashActivity splashActivity) {
            BaseActivityMVP_MembersInjector.injectPresenter(splashActivity, e0());
            BaseActivityMVP_MembersInjector.injectPreferencesHelper(splashActivity, (h) this.f15320k.get());
            return splashActivity;
        }

        private VerCvvFragment S(VerCvvFragment verCvvFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(verCvvFragment, g0());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(verCvvFragment, (h) this.f15320k.get());
            return verCvvFragment;
        }

        private WebViewGeneralActivity T(WebViewGeneralActivity webViewGeneralActivity) {
            BaseActivityMVP_MembersInjector.injectPresenter(webViewGeneralActivity, new BasePresenterEmpty());
            BaseActivityMVP_MembersInjector.injectPreferencesHelper(webViewGeneralActivity, (h) this.f15320k.get());
            return webViewGeneralActivity;
        }

        private WebViewGeneralFragment U(WebViewGeneralFragment webViewGeneralFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(webViewGeneralFragment, new BasePresenterEmpty());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(webViewGeneralFragment, (h) this.f15320k.get());
            return webViewGeneralFragment;
        }

        private void l(company.codeman.efectivale.injectors.components.a aVar, ConnectionModule connectionModule, o oVar) {
            this.f15312c = dagger.internal.b.b(c.a(aVar));
            Provider b7 = dagger.internal.b.b(company.codeman.efectivale.injectors.components.b.a(aVar));
            this.f15313d = b7;
            this.f15314e = dagger.internal.b.b(e.a(connectionModule, b7));
            Provider b8 = dagger.internal.b.b(k.a(connectionModule, this.f15312c));
            this.f15315f = b8;
            this.f15316g = dagger.internal.b.b(f.a(connectionModule, this.f15314e, b8));
            Provider b9 = dagger.internal.b.b(j.a(connectionModule));
            this.f15317h = b9;
            Provider b10 = dagger.internal.b.b(n.a(connectionModule, this.f15316g, b9));
            this.f15318i = b10;
            this.f15319j = dagger.internal.b.b(g.a(connectionModule, b10));
            this.f15320k = dagger.internal.b.b(d.a(aVar, this.f15312c));
            this.f15321l = dagger.internal.b.b(i.a(connectionModule, this.f15318i));
            this.f15322m = dagger.internal.b.b(m.a(connectionModule, this.f15318i));
            this.f15323n = dagger.internal.b.b(l.a(connectionModule, this.f15318i));
            this.f15324o = dagger.internal.b.b(company.codeman.efectivale.injectors.components.h.a(connectionModule, this.f15318i));
        }

        private AccessActivity m(AccessActivity accessActivity) {
            BaseActivityMVP_MembersInjector.injectPresenter(accessActivity, b());
            BaseActivityMVP_MembersInjector.injectPreferencesHelper(accessActivity, (h) this.f15320k.get());
            return accessActivity;
        }

        private AddNewCardActivity n(AddNewCardActivity addNewCardActivity) {
            BaseActivityMVP_MembersInjector.injectPresenter(addNewCardActivity, new BasePresenterEmpty());
            BaseActivityMVP_MembersInjector.injectPreferencesHelper(addNewCardActivity, (h) this.f15320k.get());
            return addNewCardActivity;
        }

        private AddNewCardFragment o(AddNewCardFragment addNewCardFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(addNewCardFragment, c());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(addNewCardFragment, (h) this.f15320k.get());
            return addNewCardFragment;
        }

        private AdministratorCardsBalanceActivity p(AdministratorCardsBalanceActivity administratorCardsBalanceActivity) {
            BaseActivityMVP_MembersInjector.injectPresenter(administratorCardsBalanceActivity, new BasePresenterEmpty());
            BaseActivityMVP_MembersInjector.injectPreferencesHelper(administratorCardsBalanceActivity, (h) this.f15320k.get());
            return administratorCardsBalanceActivity;
        }

        private AdministratorCardsBalanceFragment q(AdministratorCardsBalanceFragment administratorCardsBalanceFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(administratorCardsBalanceFragment, e());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(administratorCardsBalanceFragment, (h) this.f15320k.get());
            return administratorCardsBalanceFragment;
        }

        private AdministratorCardsFragment r(AdministratorCardsFragment administratorCardsFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(administratorCardsFragment, j());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(administratorCardsFragment, (h) this.f15320k.get());
            return administratorCardsFragment;
        }

        private AllPromotionsActivity s(AllPromotionsActivity allPromotionsActivity) {
            BaseActivityMVP_MembersInjector.injectPresenter(allPromotionsActivity, new AllPromotionsPresenter());
            BaseActivityMVP_MembersInjector.injectPreferencesHelper(allPromotionsActivity, (h) this.f15320k.get());
            return allPromotionsActivity;
        }

        private CardAdministrationActivity t(CardAdministrationActivity cardAdministrationActivity) {
            BaseActivityMVP_MembersInjector.injectPresenter(cardAdministrationActivity, new BasePresenterEmpty());
            BaseActivityMVP_MembersInjector.injectPreferencesHelper(cardAdministrationActivity, (h) this.f15320k.get());
            return cardAdministrationActivity;
        }

        private CardAdministrationFragment u(CardAdministrationFragment cardAdministrationFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(cardAdministrationFragment, e());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(cardAdministrationFragment, (h) this.f15320k.get());
            return cardAdministrationFragment;
        }

        private CardBalanceFragment v(CardBalanceFragment cardBalanceFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(cardBalanceFragment, g());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(cardBalanceFragment, (h) this.f15320k.get());
            return cardBalanceFragment;
        }

        private CardManagementActivity w(CardManagementActivity cardManagementActivity) {
            BaseActivityMVP_MembersInjector.injectPresenter(cardManagementActivity, g());
            BaseActivityMVP_MembersInjector.injectPreferencesHelper(cardManagementActivity, (h) this.f15320k.get());
            return cardManagementActivity;
        }

        private CardManagementFragment x(CardManagementFragment cardManagementFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(cardManagementFragment, g());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(cardManagementFragment, (h) this.f15320k.get());
            return cardManagementFragment;
        }

        private CardManagementHeaderFragment y(CardManagementHeaderFragment cardManagementHeaderFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(cardManagementHeaderFragment, g());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(cardManagementHeaderFragment, (h) this.f15320k.get());
            return cardManagementHeaderFragment;
        }

        private CardRefundBalanceFragment z(CardRefundBalanceFragment cardRefundBalanceFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(cardRefundBalanceFragment, e());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(cardRefundBalanceFragment, (h) this.f15320k.get());
            return cardRefundBalanceFragment;
        }

        x1 V() {
            return s.a(this.f15310a, (LocationEntity) this.f15323n.get());
        }

        x4.a W() {
            return new x4.a(a());
        }

        company.codeman.efectivale.navigations.access.login.c X() {
            return new company.codeman.efectivale.navigations.access.login.c(a());
        }

        e2 Y() {
            return t.a(this.f15310a, (MovementsEntity) this.f15322m.get());
        }

        MyCardPresenter Z() {
            return new MyCardPresenter(Y());
        }

        i0 a() {
            return p.a(this.f15310a, (AccessEntity) this.f15319j.get());
        }

        MyProfilePresenter a0() {
            return new MyProfilePresenter(a());
        }

        w4.d b() {
            return new w4.d(a());
        }

        y4.d b0() {
            return new y4.d(a(), f());
        }

        AddNewCardPresenter c() {
            return new AddNewCardPresenter(f());
        }

        z4.e c0() {
            return new z4.e(a());
        }

        b1 d() {
            return q.a(this.f15310a, (AdministrationEntity) this.f15324o.get());
        }

        company.codeman.efectivale.navigations.access.register.d d0() {
            return new company.codeman.efectivale.navigations.access.register.d(a());
        }

        AdministratorCardsPresenter e() {
            return new AdministratorCardsPresenter(d());
        }

        a5.a e0() {
            return new a5.a(a());
        }

        s1 f() {
            return r.a(this.f15310a, (CardManagementEntity) this.f15321l.get());
        }

        j2 f0() {
            return new j2((CardManagementEntity) this.f15321l.get());
        }

        CardManagementPresenter g() {
            return new CardManagementPresenter(f());
        }

        VerCvvPresenter g0() {
            return new VerCvvPresenter(f0());
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public Context getContext() {
            return (Context) this.f15312c.get();
        }

        ChangePasswordPresenter h() {
            return new ChangePasswordPresenter(a());
        }

        EfectiMapsPresenter i() {
            return new EfectiMapsPresenter(V());
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(SplashActivity splashActivity) {
            R(splashActivity);
        }

        HomeAdminPresenter j() {
            return new HomeAdminPresenter(d());
        }

        HomePresenter k() {
            return new HomePresenter(a());
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(AccessActivity accessActivity) {
            m(accessActivity);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(LoginFragment loginFragment) {
            L(loginFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(RegisterFragment registerFragment) {
            Q(registerFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(NewPasswordFragment newPasswordFragment) {
            O(newPasswordFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(RecoverPasswordFragment recoverPasswordFragment) {
            P(recoverPasswordFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(HomeActivity homeActivity) {
            I(homeActivity);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(MyCardFragment myCardFragment) {
            M(myCardFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(MyProfileFragment myProfileFragment) {
            N(myProfileFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(ContactFragment contactFragment) {
            E(contactFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(CardManagementActivity cardManagementActivity) {
            w(cardManagementActivity);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(CardManagementFragment cardManagementFragment) {
            x(cardManagementFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(CvvManagementActivity cvvManagementActivity) {
            F(cvvManagementActivity);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(VerCvvFragment verCvvFragment) {
            S(verCvvFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(CardBalanceFragment cardBalanceFragment) {
            v(cardBalanceFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(CardReplacementFragment cardReplacementFragment) {
            A(cardReplacementFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(CardManagementHeaderFragment cardManagementHeaderFragment) {
            y(cardManagementHeaderFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(AddNewCardActivity addNewCardActivity) {
            n(addNewCardActivity);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(AddNewCardFragment addNewCardFragment) {
            o(addNewCardFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(EfectiMapsFragment efectiMapsFragment) {
            H(efectiMapsFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(AdministratorCardsFragment administratorCardsFragment) {
            r(administratorCardsFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(AdministratorCardsBalanceActivity administratorCardsBalanceActivity) {
            p(administratorCardsBalanceActivity);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(AdministratorCardsBalanceFragment administratorCardsBalanceFragment) {
            q(administratorCardsBalanceFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(WebViewGeneralActivity webViewGeneralActivity) {
            T(webViewGeneralActivity);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(WebViewGeneralFragment webViewGeneralFragment) {
            U(webViewGeneralFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(EfectiMapsActivity efectiMapsActivity) {
            G(efectiMapsActivity);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(LoginAdminFragment loginAdminFragment) {
            K(loginAdminFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(CardAdministrationActivity cardAdministrationActivity) {
            t(cardAdministrationActivity);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(CardAdministrationFragment cardAdministrationFragment) {
            u(cardAdministrationFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(CardRefundBalanceFragment cardRefundBalanceFragment) {
            z(cardRefundBalanceFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(ChangeCardParametersFragment changeCardParametersFragment) {
            B(changeCardParametersFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(LastTransactionsFragment lastTransactionsFragment) {
            J(lastTransactionsFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(AllPromotionsActivity allPromotionsActivity) {
            s(allPromotionsActivity);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(ChangePasswordFragment changePasswordFragment) {
            D(changePasswordFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(ChangePasswordActivity changePasswordActivity) {
            C(changePasswordActivity);
        }
    }

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private company.codeman.efectivale.injectors.components.a f15325a;

        /* renamed from: b, reason: collision with root package name */
        private ConnectionModule f15326b;

        /* renamed from: c, reason: collision with root package name */
        private o f15327c;

        public b a(company.codeman.efectivale.injectors.components.a aVar) {
            this.f15325a = (company.codeman.efectivale.injectors.components.a) dagger.internal.c.b(aVar);
            return this;
        }

        public ApplicationComponent b() {
            dagger.internal.c.a(this.f15325a, company.codeman.efectivale.injectors.components.a.class);
            if (this.f15326b == null) {
                this.f15326b = new ConnectionModule();
            }
            if (this.f15327c == null) {
                this.f15327c = new o();
            }
            return new C0171a(this.f15325a, this.f15326b, this.f15327c);
        }

        private b() {
        }
    }

    public static b a() {
        return new b();
    }
}
