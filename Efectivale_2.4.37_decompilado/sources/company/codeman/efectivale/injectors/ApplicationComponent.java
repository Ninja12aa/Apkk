package company.codeman.efectivale.injectors;

import android.content.Context;
import company.codeman.efectivale.navigations.access.AccessActivity;
import company.codeman.efectivale.navigations.access.login.LoginFragment;
import company.codeman.efectivale.navigations.access.loginadmin.LoginAdminFragment;
import company.codeman.efectivale.navigations.access.newpassword.NewPasswordFragment;
import company.codeman.efectivale.navigations.access.recoverpassword.RecoverPasswordFragment;
import company.codeman.efectivale.navigations.access.register.RegisterFragment;
import company.codeman.efectivale.navigations.home.ContactFragment;
import company.codeman.efectivale.navigations.home.HomeActivity;
import company.codeman.efectivale.navigations.home.MyProfile.ChangePassword.ChangePasswordActivity;
import company.codeman.efectivale.navigations.home.MyProfile.ChangePassword.ChangePasswordFragment;
import company.codeman.efectivale.navigations.home.MyProfile.MyProfileFragment;
import company.codeman.efectivale.navigations.home.addnewcard.AddNewCardActivity;
import company.codeman.efectivale.navigations.home.addnewcard.AddNewCardFragment;
import company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsFragment;
import company.codeman.efectivale.navigations.home.administratorscards.cardadministration.CardAdministrationActivity;
import company.codeman.efectivale.navigations.home.administratorscards.cardadministration.CardAdministrationFragment;
import company.codeman.efectivale.navigations.home.administratorscards.cardbalanceasing.AdministratorCardsBalanceActivity;
import company.codeman.efectivale.navigations.home.administratorscards.cardbalanceasing.AdministratorCardsBalanceFragment;
import company.codeman.efectivale.navigations.home.administratorscards.cardrefundbalance.CardRefundBalanceFragment;
import company.codeman.efectivale.navigations.home.administratorscards.changecardparameters.ChangeCardParametersFragment;
import company.codeman.efectivale.navigations.home.administratorscards.lasttransactions.LastTransactionsFragment;
import company.codeman.efectivale.navigations.home.cardmanagement.CardBalanceFragment;
import company.codeman.efectivale.navigations.home.cardmanagement.CardManagementActivity;
import company.codeman.efectivale.navigations.home.cardmanagement.CardManagementFragment;
import company.codeman.efectivale.navigations.home.cardmanagement.CardManagementHeaderFragment;
import company.codeman.efectivale.navigations.home.cardmanagement.CardReplacementFragment;
import company.codeman.efectivale.navigations.home.mycardsfragment.MyCardFragment;
import company.codeman.efectivale.navigations.home.mycardsfragment.attachproof.AttachProofActivity;
import company.codeman.efectivale.navigations.home.mycardsfragment.attachproof.AttachProofFragment;
import company.codeman.efectivale.navigations.home.mycardsfragment.cvvmanagement.CvvManagementActivity;
import company.codeman.efectivale.navigations.home.mycardsfragment.cvvmanagement.VerCvvFragment;
import company.codeman.efectivale.navigations.home.mycardsfragment.efectimaps.EfectiMapsActivity;
import company.codeman.efectivale.navigations.home.mycardsfragment.efectimaps.EfectiMapsFragment;
import company.codeman.efectivale.navigations.home.mycardsfragment.promociones.AllPromotionsActivity;
import company.codeman.efectivale.navigations.home.webviewgeneral.WebViewGeneralActivity;
import company.codeman.efectivale.navigations.home.webviewgeneral.WebViewGeneralFragment;
import company.codeman.efectivale.navigations.splash.SplashActivity;
import dagger.Component;
import javax.inject.Singleton;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Component
@Singleton
/* loaded from: classes.dex */
public interface ApplicationComponent {
    Context getContext();

    void inject(AccessActivity accessActivity);

    void inject(LoginFragment loginFragment);

    void inject(LoginAdminFragment loginAdminFragment);

    void inject(NewPasswordFragment newPasswordFragment);

    void inject(RecoverPasswordFragment recoverPasswordFragment);

    void inject(RegisterFragment registerFragment);

    void inject(ContactFragment contactFragment);

    void inject(HomeActivity homeActivity);

    void inject(ChangePasswordActivity changePasswordActivity);

    void inject(ChangePasswordFragment changePasswordFragment);

    void inject(MyProfileFragment myProfileFragment);

    void inject(AddNewCardActivity addNewCardActivity);

    void inject(AddNewCardFragment addNewCardFragment);

    void inject(AdministratorCardsFragment administratorCardsFragment);

    void inject(CardAdministrationActivity cardAdministrationActivity);

    void inject(CardAdministrationFragment cardAdministrationFragment);

    void inject(AdministratorCardsBalanceActivity administratorCardsBalanceActivity);

    void inject(AdministratorCardsBalanceFragment administratorCardsBalanceFragment);

    void inject(CardRefundBalanceFragment cardRefundBalanceFragment);

    void inject(ChangeCardParametersFragment changeCardParametersFragment);

    void inject(LastTransactionsFragment lastTransactionsFragment);

    void inject(CardBalanceFragment cardBalanceFragment);

    void inject(CardManagementActivity cardManagementActivity);

    void inject(CardManagementFragment cardManagementFragment);

    void inject(CardManagementHeaderFragment cardManagementHeaderFragment);

    void inject(CardReplacementFragment cardReplacementFragment);

    void inject(MyCardFragment myCardFragment);

    void inject(AttachProofActivity attachProofActivity);

    void inject(AttachProofFragment attachProofFragment);

    void inject(CvvManagementActivity cvvManagementActivity);

    void inject(VerCvvFragment verCvvFragment);

    void inject(EfectiMapsActivity efectiMapsActivity);

    void inject(EfectiMapsFragment efectiMapsFragment);

    void inject(AllPromotionsActivity allPromotionsActivity);

    void inject(WebViewGeneralActivity webViewGeneralActivity);

    void inject(WebViewGeneralFragment webViewGeneralFragment);

    void inject(SplashActivity splashActivity);
}
