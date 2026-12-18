using Colibri.App.Features;
using Colibri.App.Features.Auth;
using Colibri.App.Features.Home;
using Colibri.App.Features.Home.Home;
using Colibri.App.Features.Home.Menu;
using Colibri.App.Features.Home.Transfer;
using Colibri.App.Features.Movements;
using Colibri.App.Features.Movements.Clarifications;
using Colibri.App.Features.Pockets;
using Colibri.App.Features.Profile;
using Colibri.App.Features.Profile.UserInfo;
using Microsoft.Extensions.DependencyInjection;
using Microsoft.Maui.Hosting;

namespace Colibri.App.Helpers.Extensions;

public static class PagesExtensions
{
	public static MauiAppBuilder RegisterPages(this MauiAppBuilder builder)
	{
		builder.Services.AddSingleton<BasePage>();
		builder.Services.AddTransient<LoginPage>();
		builder.Services.AddTransient<EmailLoginPage>();
		builder.Services.AddTransient<SecretUserPageLoginPage>();
		builder.Services.AddTransient<HomePage>();
		builder.Services.AddTransient<AccountDetailsPage>();
		builder.Services.AddTransient<MovementsPage>();
		builder.Services.AddTransient<MyCardsPage>();
		builder.Services.AddTransient<AddCardsPage>();
		builder.Services.AddTransient<MenuPage>();
		builder.Services.AddTransient<MyProfilePage>();
		builder.Services.AddTransient<TransferC2C>();
		builder.Services.AddTransient<OriginAccount>();
		builder.Services.AddTransient<DestinationAccount>();
		builder.Services.AddTransient<ConfirmData>();
		builder.Services.AddTransient<Voucher>();
		builder.Services.AddTransient<VerifyTransaction>();
		builder.Services.AddTransient<ClarificationResult>();
		builder.Services.AddTransient<ClarificationDetail>();
		builder.Services.AddTransient<GeneralConditionsPage>();
		builder.Services.AddTransient<DuplicateChargesBottomSheet>();
		builder.Services.AddTransient<ReplacementDueToTheftOrLoss>();
		builder.Services.AddTransient<TypeClarification>();
		builder.Services.AddTransient<RequestFundsPage>();
		builder.Services.AddTransient<ControlsPage>();
		builder.Services.AddTransient<ChatIntercomPage>();
		builder.Services.AddTransient<GenericWebViewPage>();
		builder.Services.AddTransient<ExpenseVerificationPage>();
		builder.Services.AddTransient<SecurityPage>();
		builder.Services.AddTransient<ConfirmUserDataPage>();
		builder.Services.AddTransient<UpdateUserDataPage>();
		builder.Services.AddTransient<PocketPage>();
		builder.Services.AddTransient<MyPocketsPage>();
		return builder;
	}
}
