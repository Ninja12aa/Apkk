package v4;

import android.content.Context;
import b5.f;
import company.codeman.efectivale.base.BaseActivityMVP_MembersInjector;
import company.codeman.efectivale.base.BaseFragmentMVP_MembersInjector;
import company.codeman.efectivale.base.BasePresenterEmpty;
import company.codeman.efectivale.connection.entities.AccessEntity;
import company.codeman.efectivale.connection.entities.AdministrationEntity;
import company.codeman.efectivale.connection.entities.CardManagementEntity;
import company.codeman.efectivale.connection.entities.ExpensesEntity;
import company.codeman.efectivale.connection.entities.LocationEntity;
import company.codeman.efectivale.connection.entities.MovementsEntity;
import company.codeman.efectivale.connection.entities.ReceiptsEntity;
import company.codeman.efectivale.injectors.ApplicationComponent;
import company.codeman.efectivale.injectors.components.ConnectionModule;
import company.codeman.efectivale.injectors.components.c;
import company.codeman.efectivale.injectors.components.d;
import company.codeman.efectivale.injectors.components.e;
import company.codeman.efectivale.injectors.components.g;
import company.codeman.efectivale.injectors.components.h;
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
import company.codeman.efectivale.injectors.components.u;
import company.codeman.efectivale.injectors.components.v;
import company.codeman.efectivale.injectors.components.w;
import company.codeman.efectivale.injectors.components.x;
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
import company.codeman.efectivale.navigations.home.mycardsfragment.attachproof.AttachProofActivity;
import company.codeman.efectivale.navigations.home.mycardsfragment.attachproof.AttachProofFragment;
import company.codeman.efectivale.navigations.home.mycardsfragment.attachproof.AttachProofPresenter;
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
import t4.a2;
import t4.b1;
import t4.h2;
import t4.i0;
import t4.k2;
import t4.p2;
import t4.s1;
import t4.v1;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: v4.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0171a implements ApplicationComponent {

        /* renamed from: a, reason: collision with root package name */
        private final q f15322a;

        /* renamed from: b, reason: collision with root package name */
        private final C0171a f15323b = this;

        /* renamed from: c, reason: collision with root package name */
        Provider f15324c;

        /* renamed from: d, reason: collision with root package name */
        Provider f15325d;

        /* renamed from: e, reason: collision with root package name */
        Provider f15326e;

        /* renamed from: f, reason: collision with root package name */
        Provider f15327f;

        /* renamed from: g, reason: collision with root package name */
        Provider f15328g;

        /* renamed from: h, reason: collision with root package name */
        Provider f15329h;

        /* renamed from: i, reason: collision with root package name */
        Provider f15330i;

        /* renamed from: j, reason: collision with root package name */
        Provider f15331j;

        /* renamed from: k, reason: collision with root package name */
        Provider f15332k;

        /* renamed from: l, reason: collision with root package name */
        Provider f15333l;

        /* renamed from: m, reason: collision with root package name */
        Provider f15334m;

        /* renamed from: n, reason: collision with root package name */
        Provider f15335n;

        /* renamed from: o, reason: collision with root package name */
        Provider f15336o;

        /* renamed from: p, reason: collision with root package name */
        Provider f15337p;

        /* renamed from: q, reason: collision with root package name */
        Provider f15338q;

        C0171a(company.codeman.efectivale.injectors.components.a aVar, ConnectionModule connectionModule, q qVar) {
            this.f15322a = qVar;
            n(aVar, connectionModule, qVar);
        }

        private CardManagementActivity A(CardManagementActivity cardManagementActivity) {
            BaseActivityMVP_MembersInjector.injectPresenter(cardManagementActivity, h());
            BaseActivityMVP_MembersInjector.injectPreferencesHelper(cardManagementActivity, (f) this.f15332k.get());
            return cardManagementActivity;
        }

        private CardManagementFragment B(CardManagementFragment cardManagementFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(cardManagementFragment, h());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(cardManagementFragment, (f) this.f15332k.get());
            return cardManagementFragment;
        }

        private CardManagementHeaderFragment C(CardManagementHeaderFragment cardManagementHeaderFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(cardManagementHeaderFragment, h());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(cardManagementHeaderFragment, (f) this.f15332k.get());
            return cardManagementHeaderFragment;
        }

        private CardRefundBalanceFragment D(CardRefundBalanceFragment cardRefundBalanceFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(cardRefundBalanceFragment, e());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(cardRefundBalanceFragment, (f) this.f15332k.get());
            return cardRefundBalanceFragment;
        }

        private CardReplacementFragment E(CardReplacementFragment cardReplacementFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(cardReplacementFragment, h());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(cardReplacementFragment, (f) this.f15332k.get());
            return cardReplacementFragment;
        }

        private ChangeCardParametersFragment F(ChangeCardParametersFragment changeCardParametersFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(changeCardParametersFragment, e());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(changeCardParametersFragment, (f) this.f15332k.get());
            return changeCardParametersFragment;
        }

        private ChangePasswordActivity G(ChangePasswordActivity changePasswordActivity) {
            BaseActivityMVP_MembersInjector.injectPresenter(changePasswordActivity, i());
            BaseActivityMVP_MembersInjector.injectPreferencesHelper(changePasswordActivity, (f) this.f15332k.get());
            return changePasswordActivity;
        }

        private ChangePasswordFragment H(ChangePasswordFragment changePasswordFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(changePasswordFragment, i());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(changePasswordFragment, (f) this.f15332k.get());
            return changePasswordFragment;
        }

        private ContactFragment I(ContactFragment contactFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(contactFragment, new BasePresenterEmpty());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(contactFragment, (f) this.f15332k.get());
            return contactFragment;
        }

        private CvvManagementActivity J(CvvManagementActivity cvvManagementActivity) {
            BaseActivityMVP_MembersInjector.injectPresenter(cvvManagementActivity, l0());
            BaseActivityMVP_MembersInjector.injectPreferencesHelper(cvvManagementActivity, (f) this.f15332k.get());
            return cvvManagementActivity;
        }

        private EfectiMapsActivity K(EfectiMapsActivity efectiMapsActivity) {
            BaseActivityMVP_MembersInjector.injectPresenter(efectiMapsActivity, new BasePresenterEmpty());
            BaseActivityMVP_MembersInjector.injectPreferencesHelper(efectiMapsActivity, (f) this.f15332k.get());
            return efectiMapsActivity;
        }

        private EfectiMapsFragment L(EfectiMapsFragment efectiMapsFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(efectiMapsFragment, j());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(efectiMapsFragment, (f) this.f15332k.get());
            return efectiMapsFragment;
        }

        private HomeActivity M(HomeActivity homeActivity) {
            BaseActivityMVP_MembersInjector.injectPresenter(homeActivity, m());
            BaseActivityMVP_MembersInjector.injectPreferencesHelper(homeActivity, (f) this.f15332k.get());
            return homeActivity;
        }

        private LastTransactionsFragment N(LastTransactionsFragment lastTransactionsFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(lastTransactionsFragment, e());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(lastTransactionsFragment, (f) this.f15332k.get());
            return lastTransactionsFragment;
        }

        private LoginAdminFragment O(LoginAdminFragment loginAdminFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(loginAdminFragment, a0());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(loginAdminFragment, (f) this.f15332k.get());
            return loginAdminFragment;
        }

        private LoginFragment P(LoginFragment loginFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(loginFragment, b0());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(loginFragment, (f) this.f15332k.get());
            return loginFragment;
        }

        private MyCardFragment Q(MyCardFragment myCardFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(myCardFragment, d0());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(myCardFragment, (f) this.f15332k.get());
            return myCardFragment;
        }

        private MyProfileFragment R(MyProfileFragment myProfileFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(myProfileFragment, e0());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(myProfileFragment, (f) this.f15332k.get());
            return myProfileFragment;
        }

        private NewPasswordFragment S(NewPasswordFragment newPasswordFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(newPasswordFragment, f0());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(newPasswordFragment, (f) this.f15332k.get());
            return newPasswordFragment;
        }

        private RecoverPasswordFragment T(RecoverPasswordFragment recoverPasswordFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(recoverPasswordFragment, h0());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(recoverPasswordFragment, (f) this.f15332k.get());
            return recoverPasswordFragment;
        }

        private RegisterFragment U(RegisterFragment registerFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(registerFragment, i0());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(registerFragment, (f) this.f15332k.get());
            return registerFragment;
        }

        private SplashActivity V(SplashActivity splashActivity) {
            BaseActivityMVP_MembersInjector.injectPresenter(splashActivity, j0());
            BaseActivityMVP_MembersInjector.injectPreferencesHelper(splashActivity, (f) this.f15332k.get());
            return splashActivity;
        }

        private VerCvvFragment W(VerCvvFragment verCvvFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(verCvvFragment, l0());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(verCvvFragment, (f) this.f15332k.get());
            return verCvvFragment;
        }

        private WebViewGeneralActivity X(WebViewGeneralActivity webViewGeneralActivity) {
            BaseActivityMVP_MembersInjector.injectPresenter(webViewGeneralActivity, new BasePresenterEmpty());
            BaseActivityMVP_MembersInjector.injectPreferencesHelper(webViewGeneralActivity, (f) this.f15332k.get());
            return webViewGeneralActivity;
        }

        private WebViewGeneralFragment Y(WebViewGeneralFragment webViewGeneralFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(webViewGeneralFragment, new BasePresenterEmpty());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(webViewGeneralFragment, (f) this.f15332k.get());
            return webViewGeneralFragment;
        }

        private void n(company.codeman.efectivale.injectors.components.a aVar, ConnectionModule connectionModule, q qVar) {
            this.f15324c = dagger.internal.b.b(c.a(aVar));
            Provider b7 = dagger.internal.b.b(company.codeman.efectivale.injectors.components.b.a(aVar));
            this.f15325d = b7;
            this.f15326e = dagger.internal.b.b(e.a(connectionModule, b7));
            Provider b8 = dagger.internal.b.b(l.a(connectionModule, this.f15324c));
            this.f15327f = b8;
            this.f15328g = dagger.internal.b.b(company.codeman.efectivale.injectors.components.f.a(connectionModule, this.f15326e, b8));
            Provider b9 = dagger.internal.b.b(j.a(connectionModule));
            this.f15329h = b9;
            Provider b10 = dagger.internal.b.b(p.a(connectionModule, this.f15328g, b9));
            this.f15330i = b10;
            this.f15331j = dagger.internal.b.b(g.a(connectionModule, b10));
            this.f15332k = dagger.internal.b.b(d.a(aVar, this.f15324c));
            this.f15333l = dagger.internal.b.b(i.a(connectionModule, this.f15330i));
            this.f15334m = dagger.internal.b.b(n.a(connectionModule, this.f15330i));
            this.f15335n = dagger.internal.b.b(o.a(connectionModule, this.f15330i));
            this.f15336o = dagger.internal.b.b(k.a(connectionModule, this.f15330i));
            this.f15337p = dagger.internal.b.b(m.a(connectionModule, this.f15330i));
            this.f15338q = dagger.internal.b.b(h.a(connectionModule, this.f15330i));
        }

        private AccessActivity o(AccessActivity accessActivity) {
            BaseActivityMVP_MembersInjector.injectPresenter(accessActivity, b());
            BaseActivityMVP_MembersInjector.injectPreferencesHelper(accessActivity, (f) this.f15332k.get());
            return accessActivity;
        }

        private AddNewCardActivity p(AddNewCardActivity addNewCardActivity) {
            BaseActivityMVP_MembersInjector.injectPresenter(addNewCardActivity, new BasePresenterEmpty());
            BaseActivityMVP_MembersInjector.injectPreferencesHelper(addNewCardActivity, (f) this.f15332k.get());
            return addNewCardActivity;
        }

        private AddNewCardFragment q(AddNewCardFragment addNewCardFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(addNewCardFragment, c());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(addNewCardFragment, (f) this.f15332k.get());
            return addNewCardFragment;
        }

        private AdministratorCardsBalanceActivity r(AdministratorCardsBalanceActivity administratorCardsBalanceActivity) {
            BaseActivityMVP_MembersInjector.injectPresenter(administratorCardsBalanceActivity, new BasePresenterEmpty());
            BaseActivityMVP_MembersInjector.injectPreferencesHelper(administratorCardsBalanceActivity, (f) this.f15332k.get());
            return administratorCardsBalanceActivity;
        }

        private AdministratorCardsBalanceFragment s(AdministratorCardsBalanceFragment administratorCardsBalanceFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(administratorCardsBalanceFragment, e());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(administratorCardsBalanceFragment, (f) this.f15332k.get());
            return administratorCardsBalanceFragment;
        }

        private AdministratorCardsFragment t(AdministratorCardsFragment administratorCardsFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(administratorCardsFragment, l());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(administratorCardsFragment, (f) this.f15332k.get());
            return administratorCardsFragment;
        }

        private AllPromotionsActivity u(AllPromotionsActivity allPromotionsActivity) {
            BaseActivityMVP_MembersInjector.injectPresenter(allPromotionsActivity, new AllPromotionsPresenter());
            BaseActivityMVP_MembersInjector.injectPreferencesHelper(allPromotionsActivity, (f) this.f15332k.get());
            return allPromotionsActivity;
        }

        private AttachProofActivity v(AttachProofActivity attachProofActivity) {
            BaseActivityMVP_MembersInjector.injectPresenter(attachProofActivity, new BasePresenterEmpty());
            BaseActivityMVP_MembersInjector.injectPreferencesHelper(attachProofActivity, (f) this.f15332k.get());
            return attachProofActivity;
        }

        private AttachProofFragment w(AttachProofFragment attachProofFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(attachProofFragment, f());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(attachProofFragment, (f) this.f15332k.get());
            return attachProofFragment;
        }

        private CardAdministrationActivity x(CardAdministrationActivity cardAdministrationActivity) {
            BaseActivityMVP_MembersInjector.injectPresenter(cardAdministrationActivity, new BasePresenterEmpty());
            BaseActivityMVP_MembersInjector.injectPreferencesHelper(cardAdministrationActivity, (f) this.f15332k.get());
            return cardAdministrationActivity;
        }

        private CardAdministrationFragment y(CardAdministrationFragment cardAdministrationFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(cardAdministrationFragment, e());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(cardAdministrationFragment, (f) this.f15332k.get());
            return cardAdministrationFragment;
        }

        private CardBalanceFragment z(CardBalanceFragment cardBalanceFragment) {
            BaseFragmentMVP_MembersInjector.injectPresenter(cardBalanceFragment, h());
            BaseFragmentMVP_MembersInjector.injectPreferencesHelper(cardBalanceFragment, (f) this.f15332k.get());
            return cardBalanceFragment;
        }

        a2 Z() {
            return v.a(this.f15322a, (LocationEntity) this.f15337p.get());
        }

        i0 a() {
            return r.a(this.f15322a, (AccessEntity) this.f15331j.get());
        }

        x4.a a0() {
            return new x4.a(a());
        }

        w4.d b() {
            return new w4.d(a());
        }

        company.codeman.efectivale.navigations.access.login.c b0() {
            return new company.codeman.efectivale.navigations.access.login.c(a());
        }

        AddNewCardPresenter c() {
            return new AddNewCardPresenter(g());
        }

        h2 c0() {
            return w.a(this.f15322a, (MovementsEntity) this.f15334m.get());
        }

        b1 d() {
            return s.a(this.f15322a, (AdministrationEntity) this.f15338q.get());
        }

        MyCardPresenter d0() {
            return new MyCardPresenter(c0());
        }

        AdministratorCardsPresenter e() {
            return new AdministratorCardsPresenter(d());
        }

        MyProfilePresenter e0() {
            return new MyProfilePresenter(a());
        }

        AttachProofPresenter f() {
            return new AttachProofPresenter(g0(), k());
        }

        y4.d f0() {
            return new y4.d(a(), g());
        }

        s1 g() {
            return t.a(this.f15322a, (CardManagementEntity) this.f15333l.get());
        }

        k2 g0() {
            return x.a(this.f15322a, (ReceiptsEntity) this.f15335n.get());
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public Context getContext() {
            return (Context) this.f15324c.get();
        }

        CardManagementPresenter h() {
            return new CardManagementPresenter(g());
        }

        z4.e h0() {
            return new z4.e(a());
        }

        ChangePasswordPresenter i() {
            return new ChangePasswordPresenter(a());
        }

        company.codeman.efectivale.navigations.access.register.d i0() {
            return new company.codeman.efectivale.navigations.access.register.d(a());
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(SplashActivity splashActivity) {
            V(splashActivity);
        }

        EfectiMapsPresenter j() {
            return new EfectiMapsPresenter(Z());
        }

        a5.a j0() {
            return new a5.a(a());
        }

        v1 k() {
            return u.a(this.f15322a, (ExpensesEntity) this.f15336o.get());
        }

        p2 k0() {
            return new p2((CardManagementEntity) this.f15333l.get());
        }

        HomeAdminPresenter l() {
            return new HomeAdminPresenter(d());
        }

        VerCvvPresenter l0() {
            return new VerCvvPresenter(k0());
        }

        HomePresenter m() {
            return new HomePresenter(a());
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(AccessActivity accessActivity) {
            o(accessActivity);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(LoginFragment loginFragment) {
            P(loginFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(RegisterFragment registerFragment) {
            U(registerFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(NewPasswordFragment newPasswordFragment) {
            S(newPasswordFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(RecoverPasswordFragment recoverPasswordFragment) {
            T(recoverPasswordFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(HomeActivity homeActivity) {
            M(homeActivity);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(MyCardFragment myCardFragment) {
            Q(myCardFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(MyProfileFragment myProfileFragment) {
            R(myProfileFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(ContactFragment contactFragment) {
            I(contactFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(CardManagementActivity cardManagementActivity) {
            A(cardManagementActivity);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(CardManagementFragment cardManagementFragment) {
            B(cardManagementFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(CvvManagementActivity cvvManagementActivity) {
            J(cvvManagementActivity);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(VerCvvFragment verCvvFragment) {
            W(verCvvFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(CardBalanceFragment cardBalanceFragment) {
            z(cardBalanceFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(CardReplacementFragment cardReplacementFragment) {
            E(cardReplacementFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(CardManagementHeaderFragment cardManagementHeaderFragment) {
            C(cardManagementHeaderFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(AddNewCardActivity addNewCardActivity) {
            p(addNewCardActivity);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(AddNewCardFragment addNewCardFragment) {
            q(addNewCardFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(AttachProofActivity attachProofActivity) {
            v(attachProofActivity);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(AttachProofFragment attachProofFragment) {
            w(attachProofFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(EfectiMapsFragment efectiMapsFragment) {
            L(efectiMapsFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(AdministratorCardsFragment administratorCardsFragment) {
            t(administratorCardsFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(AdministratorCardsBalanceActivity administratorCardsBalanceActivity) {
            r(administratorCardsBalanceActivity);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(AdministratorCardsBalanceFragment administratorCardsBalanceFragment) {
            s(administratorCardsBalanceFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(WebViewGeneralActivity webViewGeneralActivity) {
            X(webViewGeneralActivity);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(WebViewGeneralFragment webViewGeneralFragment) {
            Y(webViewGeneralFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(EfectiMapsActivity efectiMapsActivity) {
            K(efectiMapsActivity);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(LoginAdminFragment loginAdminFragment) {
            O(loginAdminFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(CardAdministrationActivity cardAdministrationActivity) {
            x(cardAdministrationActivity);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(CardAdministrationFragment cardAdministrationFragment) {
            y(cardAdministrationFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(CardRefundBalanceFragment cardRefundBalanceFragment) {
            D(cardRefundBalanceFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(ChangeCardParametersFragment changeCardParametersFragment) {
            F(changeCardParametersFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(LastTransactionsFragment lastTransactionsFragment) {
            N(lastTransactionsFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(AllPromotionsActivity allPromotionsActivity) {
            u(allPromotionsActivity);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(ChangePasswordFragment changePasswordFragment) {
            H(changePasswordFragment);
        }

        @Override // company.codeman.efectivale.injectors.ApplicationComponent
        public void inject(ChangePasswordActivity changePasswordActivity) {
            G(changePasswordActivity);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private company.codeman.efectivale.injectors.components.a f15339a;

        /* renamed from: b, reason: collision with root package name */
        private ConnectionModule f15340b;

        /* renamed from: c, reason: collision with root package name */
        private q f15341c;

        public b a(company.codeman.efectivale.injectors.components.a aVar) {
            this.f15339a = (company.codeman.efectivale.injectors.components.a) dagger.internal.c.b(aVar);
            return this;
        }

        public ApplicationComponent b() {
            dagger.internal.c.a(this.f15339a, company.codeman.efectivale.injectors.components.a.class);
            if (this.f15340b == null) {
                this.f15340b = new ConnectionModule();
            }
            if (this.f15341c == null) {
                this.f15341c = new q();
            }
            return new C0171a(this.f15339a, this.f15340b, this.f15341c);
        }

        private b() {
        }
    }

    public static b a() {
        return new b();
    }
}
