using System.Diagnostics;
using System.Reflection;
using System.Runtime.CompilerServices;
using System.Runtime.Versioning;
using Colibri.App;
using Colibri.App.AppResources.Themes;
using Colibri.App.Controls;
using Colibri.App.Controls.Alert;
using Colibri.App.Controls.AppShell;
using Colibri.App.Controls.Button;
using Colibri.App.Controls.DataTemplates;
using Colibri.App.Controls.Label;
using Colibri.App.Controls.List;
using Colibri.App.Features.Auth;
using Colibri.App.Features.Home;
using Colibri.App.Features.Home.Home;
using Colibri.App.Features.Home.Menu;
using Colibri.App.Features.Home.Transfer;
using Colibri.App.Features.Movements;
using Colibri.App.Features.Movements.Clarifications;
using Colibri.App.Features.Pockets;
using Colibri.App.Features.PopUp;
using Colibri.App.Features.Profile;
using Colibri.App.Features.Profile.UserInfo;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Controls.Xaml;

[assembly: AssemblyCompany("Colibri.App")]
[assembly: AssemblyConfiguration("Release")]
[assembly: AssemblyFileVersion("1.3.23.0")]
[assembly: AssemblyInformationalVersion("1.3.023+8ae947a4b7960a5a360f8d4cc76205f8487e1094")]
[assembly: AssemblyProduct("Colibri.App")]
[assembly: AssemblyTitle("Colibri.App")]
[assembly: TargetPlatform("Android36.0")]
[assembly: SupportedOSPlatform("Android29.0")]
[assembly: XmlnsDefinition("http://schemas.microsoft.com/dotnet/maui/global", "http://schemas.microsoft.com/dotnet/2021/maui")]
[assembly: XmlnsPrefix("http://schemas.microsoft.com/dotnet/maui/global", "global")]
[assembly: XamlResourceId("Colibri.App.App.xaml", "App.xaml", typeof(App))]
[assembly: XamlResourceId("Colibri.App.AppResources.Themes.Dark.xaml", "AppResources/Themes/Dark.xaml", typeof(Dark))]
[assembly: XamlResourceId("Colibri.App.AppResources.Themes.Default.xaml", "AppResources/Themes/Default.xaml", typeof(Default))]
[assembly: XamlResourceId("Colibri.App.AppShell.xaml", "AppShell.xaml", typeof(AppShell))]
[assembly: XamlResourceId("Colibri.App.Controls.Alert.AlertPopup.xaml", "Controls/Alert/AlertPopup.xaml", typeof(AlertPopup))]
[assembly: XamlResourceId("Colibri.App.Controls.Alert.PickerPopup.xaml", "Controls/Alert/PickerPopup.xaml", typeof(PickerPopup))]
[assembly: XamlResourceId("Colibri.App.Controls.AppShell.ContentPageStyles.xaml", "Controls/AppShell/ContentPageStyles.xaml", typeof(ContentPageStyles))]
[assembly: XamlResourceId("Colibri.App.Controls.Badge.xaml", "Controls/Badge.xaml", typeof(Badge))]
[assembly: XamlResourceId("Colibri.App.Controls.Button.IconTextButton.xaml", "Controls/Button/IconTextButton.xaml", typeof(IconTextButton))]
[assembly: XamlResourceId("Colibri.App.Controls.CustomNavBar.xaml", "Controls/CustomNavBar.xaml", typeof(CustomNavBar))]
[assembly: XamlResourceId("Colibri.App.Controls.DataTemplates.CustomDetailCellWithActions.xaml", "Controls/DataTemplates/CustomDetailCellWithActions.xaml", typeof(CustomDetailCellWithActions))]
[assembly: XamlResourceId("Colibri.App.Controls.DataTemplates.CustomImageDetailCell.xaml", "Controls/DataTemplates/CustomImageDetailCell.xaml", typeof(CustomImageDetailCell))]
[assembly: XamlResourceId("Colibri.App.Controls.Label.BalanceLabel.xaml", "Controls/Label/BalanceLabel.xaml", typeof(BalanceLabel))]
[assembly: XamlResourceId("Colibri.App.Controls.List.ActionList.xaml", "Controls/List/ActionList.xaml", typeof(ActionList))]
[assembly: XamlResourceId("Colibri.App.Features.Auth.EmailLoginPage.xaml", "Features/Auth/EmailLoginPage.xaml", typeof(EmailLoginPage))]
[assembly: XamlResourceId("Colibri.App.Features.Auth.LoginPage.xaml", "Features/Auth/LoginPage.xaml", typeof(LoginPage))]
[assembly: XamlResourceId("Colibri.App.Features.Auth.SecretUserPageLoginPage.xaml", "Features/Auth/SecretUserPageLoginPage.xaml", typeof(SecretUserPageLoginPage))]
[assembly: XamlResourceId("Colibri.App.Features.Home.AddCardsPage.xaml", "Features/Home/AddCardsPage.xaml", typeof(AddCardsPage))]
[assembly: XamlResourceId("Colibri.App.Features.Home.GenericWebViewPage.xaml", "Features/Home/GenericWebViewPage.xaml", typeof(GenericWebViewPage))]
[assembly: XamlResourceId("Colibri.App.Features.Home.Home.AccountDetailsPage.xaml", "Features/Home/Home/AccountDetailsPage.xaml", typeof(AccountDetailsPage))]
[assembly: XamlResourceId("Colibri.App.Features.Home.Home.ChangeNIPPage.xaml", "Features/Home/Home/ChangeNIPPage.xaml", typeof(ChangeNIPPage))]
[assembly: XamlResourceId("Colibri.App.Features.Home.Home.ControlsPage.xaml", "Features/Home/Home/ControlsPage.xaml", typeof(ControlsPage))]
[assembly: XamlResourceId("Colibri.App.Features.Home.Home.RequestFundsPage.xaml", "Features/Home/Home/RequestFundsPage.xaml", typeof(RequestFundsPage))]
[assembly: XamlResourceId("Colibri.App.Features.Home.Home.ShowPinOfflinePage.xaml", "Features/Home/Home/ShowPinOfflinePage.xaml", typeof(ShowPinOfflinePage))]
[assembly: XamlResourceId("Colibri.App.Features.Home.HomePage.xaml", "Features/Home/HomePage.xaml", typeof(HomePage))]
[assembly: XamlResourceId("Colibri.App.Features.Home.Menu.ChatIntercomPage.xaml", "Features/Home/Menu/ChatIntercomPage.xaml", typeof(ChatIntercomPage))]
[assembly: XamlResourceId("Colibri.App.Features.Home.Menu.MyProfilePage.xaml", "Features/Home/Menu/MyProfilePage.xaml", typeof(MyProfilePage))]
[assembly: XamlResourceId("Colibri.App.Features.Home.MenuPage.xaml", "Features/Home/MenuPage.xaml", typeof(MenuPage))]
[assembly: XamlResourceId("Colibri.App.Features.Home.MovementsPage.xaml", "Features/Home/MovementsPage.xaml", typeof(MovementsPage))]
[assembly: XamlResourceId("Colibri.App.Features.Home.MyCardsPage.xaml", "Features/Home/MyCardsPage.xaml", typeof(MyCardsPage))]
[assembly: XamlResourceId("Colibri.App.Features.Home.Transfer.ConfirmData.xaml", "Features/Home/Transfer/ConfirmData.xaml", typeof(ConfirmData))]
[assembly: XamlResourceId("Colibri.App.Features.Home.Transfer.DestinationAccount.xaml", "Features/Home/Transfer/DestinationAccount.xaml", typeof(DestinationAccount))]
[assembly: XamlResourceId("Colibri.App.Features.Home.Transfer.OriginAccount.xaml", "Features/Home/Transfer/OriginAccount.xaml", typeof(OriginAccount))]
[assembly: XamlResourceId("Colibri.App.Features.Home.Transfer.TransferC2C.xaml", "Features/Home/Transfer/TransferC2C.xaml", typeof(TransferC2C))]
[assembly: XamlResourceId("Colibri.App.Features.Home.Transfer.VerifyTransaction.xaml", "Features/Home/Transfer/VerifyTransaction.xaml", typeof(VerifyTransaction))]
[assembly: XamlResourceId("Colibri.App.Features.Home.Transfer.Voucher.xaml", "Features/Home/Transfer/Voucher.xaml", typeof(Voucher))]
[assembly: XamlResourceId("Colibri.App.Features.Movements.Clarifications.ClarificationDetail.xaml", "Features/Movements/Clarifications/ClarificationDetail.xaml", typeof(ClarificationDetail))]
[assembly: XamlResourceId("Colibri.App.Features.Movements.Clarifications.ClarificationResult.xaml", "Features/Movements/Clarifications/ClarificationResult.xaml", typeof(ClarificationResult))]
[assembly: XamlResourceId("Colibri.App.Features.Movements.Clarifications.DuplicateChargesBottomSheet.xaml", "Features/Movements/Clarifications/DuplicateChargesBottomSheet.xaml", typeof(DuplicateChargesBottomSheet))]
[assembly: XamlResourceId("Colibri.App.Features.Movements.Clarifications.GeneralConditionsPage.xaml", "Features/Movements/Clarifications/GeneralConditionsPage.xaml", typeof(GeneralConditionsPage))]
[assembly: XamlResourceId("Colibri.App.Features.Movements.Clarifications.TypeClarification.xaml", "Features/Movements/Clarifications/TypeClarification.xaml", typeof(TypeClarification))]
[assembly: XamlResourceId("Colibri.App.Features.Movements.ExpenseVerificationPage.xaml", "Features/Movements/ExpenseVerificationPage.xaml", typeof(ExpenseVerificationPage))]
[assembly: XamlResourceId("Colibri.App.Features.Movements.ReplacementDueToTheftOrLoss.xaml", "Features/Movements/ReplacementDueToTheftOrLoss.xaml", typeof(ReplacementDueToTheftOrLoss))]
[assembly: XamlResourceId("Colibri.App.Features.Pockets.MyPocketsPage.xaml", "Features/Pockets/MyPocketsPage.xaml", typeof(MyPocketsPage))]
[assembly: XamlResourceId("Colibri.App.Features.Pockets.PocketPage.xaml", "Features/Pockets/PocketPage.xaml", typeof(PocketPage))]
[assembly: XamlResourceId("Colibri.App.Features.PopUp.AccountStatementMonthPopup.xaml", "Features/PopUp/AccountStatementMonthPopup.xaml", typeof(AccountStatementMonthPopup))]
[assembly: XamlResourceId("Colibri.App.Features.Profile.SecurityPage.xaml", "Features/Profile/SecurityPage.xaml", typeof(SecurityPage))]
[assembly: XamlResourceId("Colibri.App.Features.Profile.UserInfo.ConfirmUserDataPage.xaml", "Features/Profile/UserInfo/ConfirmUserDataPage.xaml", typeof(ConfirmUserDataPage))]
[assembly: XamlResourceId("Colibri.App.Features.Profile.UserInfo.UpdateUserDataPage.xaml", "Features/Profile/UserInfo/UpdateUserDataPage.xaml", typeof(UpdateUserDataPage))]
[assembly: XamlResourceId("Colibri.App.MainPage.xaml", "MainPage.xaml", typeof(MainPage))]
[assembly: XmlnsDefinition("http://schemas.microsoft.com/dotnet/maui/global", "Microsoft.Maui.Controls.Shapes", AssemblyName = "Microsoft.Maui.Controls")]
[assembly: XmlnsDefinition("http://schemas.microsoft.com/dotnet/maui/global", "Microsoft.Maui.Controls", AssemblyName = "Microsoft.Maui.Controls")]
[assembly: XmlnsDefinition("http://schemas.microsoft.com/dotnet/maui/global", "Microsoft.Maui", AssemblyName = "Microsoft.Maui")]
[assembly: XmlnsDefinition("http://schemas.microsoft.com/dotnet/maui/global", "Microsoft.Maui.Graphics", AssemblyName = "Microsoft.Maui.Graphics")]
[assembly: XmlnsDefinition("http://schemas.microsoft.com/dotnet/maui/global", "Microsoft.Maui.Controls.Xaml", AssemblyName = "Microsoft.Maui.Controls.Xaml")]
[assembly: AssemblyVersion("1.3.23.0")]
