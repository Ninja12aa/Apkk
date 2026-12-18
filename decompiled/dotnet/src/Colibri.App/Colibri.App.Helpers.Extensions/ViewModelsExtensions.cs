using Colibri.App.ViewModels;
using Colibri.App.ViewModels.Auth;
using Colibri.App.ViewModels.Home;
using Colibri.App.ViewModels.Home.Home;
using Colibri.App.ViewModels.Home.Menu;
using Colibri.App.ViewModels.Home.Transfer;
using Colibri.App.ViewModels.Movements;
using Colibri.App.ViewModels.Movements.Clarifications;
using Colibri.App.ViewModels.Pockets;
using Colibri.App.ViewModels.Popups;
using Colibri.App.ViewModels.Profile;
using Colibri.App.ViewModels.Profile.UserInfo;
using Microsoft.Extensions.DependencyInjection;
using Microsoft.Maui.Hosting;

namespace Colibri.App.Helpers.Extensions;

public static class ViewModelsExtensions
{
	public static MauiAppBuilder RegisterViewModels(this MauiAppBuilder builder)
	{
		builder.Services.AddSingleton<BaseViewModel>();
		builder.Services.AddTransient<LoginPageViewModel>();
		builder.Services.AddTransient<EmailLoginPageViewModel>();
		builder.Services.AddTransient<SecretUserPageViewModel>();
		builder.Services.AddTransient<HomePageViewModel>();
		builder.Services.AddTransient<AccountDetailsPageViewModel>();
		builder.Services.AddTransient<ChangeNipPageViewModel>();
		builder.Services.AddTransient<MyCardsPageViewModel>();
		builder.Services.AddTransient<AddCardsPageViewModel>();
		builder.Services.AddTransient<MenuPageViewModel>();
		builder.Services.AddTransient<MyProfilePageViewModel>();
		builder.Services.AddTransient<TransferC2cViewModel>();
		builder.Services.AddTransient<OriginAccountViewModel>();
		builder.Services.AddTransient<DestinationAccountViewModel>();
		builder.Services.AddTransient<ConfirmDataViewModel>();
		builder.Services.AddTransient<VoucherViewModel>();
		builder.Services.AddTransient<MovementsPageViewModel>();
		builder.Services.AddTransient<VerifyTransactionViewModel>();
		builder.Services.AddTransient<TypeClarificationViewModel>();
		builder.Services.AddTransient<VerifyTransactionViewModel>();
		builder.Services.AddTransient<ClarificationResultViewModel>();
		builder.Services.AddTransient<ClarificationDetailViewModel>();
		builder.Services.AddTransient<GeneralConditionsViewModel>();
		builder.Services.AddTransient<ReplacementDueToTheftOrLossViewModel>();
		builder.Services.AddTransient<RequestFundsViewModel>();
		builder.Services.AddTransient<ControlsViewModel>();
		builder.Services.AddTransient<ChatIntercomPageViewModel>();
		builder.Services.AddTransient<GenericWebViewViewModel>();
		builder.Services.AddTransient<ExpenseVerificationViewModel>();
		builder.Services.AddTransient<SecurityViewModel>();
		builder.Services.AddTransient<ConfirmUserDataViewModel>();
		builder.Services.AddTransient<UpdateUserDataViewModel>();
		builder.Services.AddTransient<PocketViewModel>();
		builder.Services.AddTransient<MyPocketsViewModel>();
		builder.Services.AddTransient<AccountStatementMonthPopupViewModel>();
		return builder;
	}
}
