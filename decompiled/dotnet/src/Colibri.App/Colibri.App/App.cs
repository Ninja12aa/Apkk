using System;
using System.CodeDom.Compiler;
using System.Threading.Tasks;
using Colibri.App.AppServices.Contracts;
using Colibri.App.AppServices.Managers;
using Colibri.App.Data;
using Colibri.App.Features.Auth;
using Colibri.App.Helpers;
using Colibri.App.Models.Enums;
using Colibri.App.Services.Contracts;
using Microsoft.Extensions.Configuration;
using Microsoft.Maui;
using Microsoft.Maui.ApplicationModel;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Controls.Internals;
using Microsoft.Maui.Controls.Xaml;
using Microsoft.Maui.Controls.Xaml.Internals;
using Microsoft.Maui.Graphics;
using Microsoft.Maui.Storage;

namespace Colibri.App;

[XamlFilePath("App.xaml")]
public class App : Application
{
	private readonly IAppSettingsService _appSettingsService;

	private readonly IConfiguration _configuration = ServiceLocator.GetService<IConfiguration>();

	private readonly ILogService _logService = ServiceLocator.GetService<ILogService>();

	private readonly ICrashlyticsService _crashlyticsService;

	private readonly IAnalyticsService _analyticsService;

	private readonly IPushNotificationService _pushNotificationService;

	private readonly ThemeManager _themeManager;

	private readonly IAppStatusService _appStatusService;

	private readonly IAppUpdateService _appUpdateService;

	private readonly IAlertService _alertService;

	private object _rootPage;

	private readonly ISecureStorageService _secureStorageService;

	public App(LocalDbService localDB, ISignalRService signalR, IAppSettingsService appSettings, ICryptSecurityService cryptographySecurity, ThemeManager themeManager, IAppStatusService appStatusService, IAppUpdateService appUpdateService, IAlertService alertService, IConfiguration configuration, ILogService logService, ICrashlyticsService crashlyticsService, IAnalyticsService analyticsService, IPushNotificationService pushNotificationService, ISecureStorageService secureStorageService)
	{
		_configuration = configuration;
		_logService = logService;
		_crashlyticsService = crashlyticsService;
		_analyticsService = analyticsService;
		_pushNotificationService = pushNotificationService;
		_secureStorageService = secureStorageService;
		InitializeComponent();
		_appSettingsService = appSettings;
		_themeManager = themeManager;
		_appStatusService = appStatusService;
		_appUpdateService = appUpdateService;
		_alertService = alertService;
		SessionManager.Instance.Init(localDB, signalR, _logService, _configuration, cryptographySecurity);
		CultureProvider.SetCultureInfoApp();
		_themeManager.Initialize();
		TextResourceProvider.LoadCopiesAsResourceDictionaryAsync();
		_secureStorageService.ClearOnFreshInstall();
		SetRootPage();
		_logService.LogInformation("App", "Finalizaron procesos de inicialización de la aplicación.");
	}

	protected override Window CreateWindow(IActivationState activationState)
	{
		_logService.LogInformation("CreateWindow", "Creando ventana de la aplicación.");
		try
		{
			return new Window((Page)_rootPage);
		}
		catch (Exception exception)
		{
			_logService.LogError("CreateWindow", exception);
			SessionManager.Instance.LogOutSessionAsync(LogoutType.ClearSessionAndRedirect);
			SetRootPage();
			return new Window((Page)_rootPage);
		}
	}

	protected override async void OnStart()
	{
		base.OnStart();
		_logService.LogInformation("OnStart", "Estado de la aplicación.");
		_themeManager.Initialize();
		_crashlyticsService?.InitializeAppContext();
		_analyticsService?.InitializeAppContext();
		await _pushNotificationService.InitializeAsync();
		await ValidateAppStatusAsync();
		await _appSettingsService.GetAndValidateAppSettingAsync();
		await _appUpdateService.CheckAndRequestUpdateAppAsync();
	}

	protected override void OnSleep()
	{
		base.OnSleep();
		_logService.LogInformation("OnSleep", "Estado de la aplicación.");
		SessionManager.Instance.OnSleep();
		_themeManager.CheckAndApplyTheme();
	}

	protected override void OnResume()
	{
		base.OnResume();
		_logService.LogInformation("OnResume", "Estado de la aplicación.");
		SessionManager.Instance.OnResumeAsync();
		_themeManager.CheckAndApplyTheme();
	}

	public async Task ShowLoginPageAsync(LogoutType logoutType = LogoutType.None)
	{
		try
		{
			SetRootPage();
			Application.Current.Windows[0].Page = (Page)_rootPage;
		}
		catch (Exception exception)
		{
			_logService.LogError("ShowLoginPageAsync", exception);
		}
		finally
		{
			if (logoutType != LogoutType.None)
			{
				await LogoutMessageAsync(logoutType);
			}
		}
	}

	public void ShowEmailLoginPage()
	{
		try
		{
			SetRootPage(RootPageType.EmailLoginPage);
			Application.Current.Windows[0].Page = (Page)_rootPage;
		}
		catch (Exception exception)
		{
			_logService.LogError("ShowEmailLoginPage", exception);
		}
	}

	public void ShowHomePage()
	{
		try
		{
			SetRootPage(RootPageType.Home);
			Application.Current.Windows[0].Page = (Page)_rootPage;
		}
		catch (Exception exception)
		{
			_logService.LogError("ShowHomePage", exception);
		}
	}

	private async Task ValidateAppStatusAsync()
	{
		var (flag, message) = await _appStatusService.InvalidAppStatusAsync();
		if (!flag)
		{
			return;
		}
		MainThread.BeginInvokeOnMainThread(async () =>
		{
			while (true)
			{
				await _alertService.ShowAlertAsync(message, TextResourceProvider.GetCopy("BNTA"), null);
			}
		});
	}

	private async Task LogoutMessageAsync(LogoutType logoutType)
	{
		TextResourceProvider.GetCopy("MGTS");
		_ = string.Empty;
		TextResourceProvider.GetCopy("BNTA");
		string copy;
		switch (logoutType)
		{
		default:
			return;
		case LogoutType.DueToInactivity:
			TextResourceProvider.GetCopy("MGTW");
			copy = TextResourceProvider.GetCopy("MGTEI");
			break;
		case LogoutType.Offline:
			copy = TextResourceProvider.GetCopy("MGTEO");
			break;
		case LogoutType.ColibriClientInternalServerError:
			copy = TextResourceProvider.GetCopy("MGTEIS");
			break;
		case LogoutType.ColibriClientTokenUnauthorized:
			copy = TextResourceProvider.GetCopy("MGTETU");
			break;
		case LogoutType.ColibriClientError:
			copy = TextResourceProvider.GetCopy("MGTNAFM2");
			break;
		case LogoutType.SignalRError:
			copy = TextResourceProvider.GetCopy("MGTESR");
			break;
		}
		await _alertService.ShowAlertAsync(copy, TextResourceProvider.GetCopy("BNTA"), null);
	}

	private void SetRootPage(RootPageType page = RootPageType.LoginPage)
	{
		_logService.LogInformation("SetRootPage", "Estableciendo la pagina principal..");
		string result = SecureStorage.Default.GetAsync("EmailKey").ConfigureAwait(false).GetAwaiter()
			.GetResult();
		if ((page == RootPageType.LoginPage || page == RootPageType.EmailLoginPage) && !string.IsNullOrEmpty(result))
		{
			page = RootPageType.SecretUserPageLoginPage;
		}
		_rootPage = page switch
		{
			RootPageType.Home => (object)new AppShell(), 
			RootPageType.EmailLoginPage => new NavigationPage(ServiceLocator.GetService<EmailLoginPage>()), 
			RootPageType.SecretUserPageLoginPage => (!string.IsNullOrEmpty(result)) ? new NavigationPage(new SecretUserPageLoginPage(result, saveLogin: true)) : new NavigationPage(new SecretUserPageLoginPage(result, saveLogin: false)), 
			_ => new NavigationPage(ServiceLocator.GetService<LoginPage>()), 
		};
		_logService.LogInformation("SetRootPage", $"Pagina principal establecida: {page}");
	}

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private void InitializeComponent()
	{
		string value = "\uf304";
		Setter setter = new Setter();
		Setter setter2 = new Setter();
		Setter setter3 = new Setter();
		Setter setter4 = new Setter();
		Setter setter5 = new Setter();
		DynamicResourceExtension dynamicResourceExtension = new DynamicResourceExtension();
		Setter setter6 = new Setter();
		Setter setter7 = new Setter();
		Setter setter8 = new Setter();
		Setter setter9 = new Setter();
		Setter setter10 = new Setter();
		Setter setter11 = new Setter();
		DynamicResourceExtension dynamicResourceExtension2 = new DynamicResourceExtension();
		Setter setter12 = new Setter();
		DynamicResourceExtension dynamicResourceExtension3 = new DynamicResourceExtension();
		Setter setter13 = new Setter();
		VisualState visualState = new VisualState();
		DynamicResourceExtension dynamicResourceExtension4 = new DynamicResourceExtension();
		Setter setter14 = new Setter();
		DynamicResourceExtension dynamicResourceExtension5 = new DynamicResourceExtension();
		Setter setter15 = new Setter();
		Setter setter16 = new Setter();
		VisualState visualState2 = new VisualState();
		VisualStateGroup visualStateGroup = new VisualStateGroup();
		VisualStateGroupList visualStateGroupList = new VisualStateGroupList();
		Setter setter17 = new Setter();
		Style style = new Style(typeof(Button));
		Setter setter18 = new Setter();
		Setter setter19 = new Setter();
		Setter setter20 = new Setter();
		Setter setter21 = new Setter();
		Setter setter22 = new Setter();
		Setter setter23 = new Setter();
		Setter setter24 = new Setter();
		Setter setter25 = new Setter();
		DynamicResourceExtension dynamicResourceExtension6 = new DynamicResourceExtension();
		Setter setter26 = new Setter();
		Setter setter27 = new Setter();
		Setter setter28 = new Setter();
		Setter setter29 = new Setter();
		DynamicResourceExtension dynamicResourceExtension7 = new DynamicResourceExtension();
		Setter setter30 = new Setter();
		Setter setter31 = new Setter();
		VisualState visualState3 = new VisualState();
		DynamicResourceExtension dynamicResourceExtension8 = new DynamicResourceExtension();
		Setter setter32 = new Setter();
		DynamicResourceExtension dynamicResourceExtension9 = new DynamicResourceExtension();
		Setter setter33 = new Setter();
		Setter setter34 = new Setter();
		VisualState visualState4 = new VisualState();
		VisualStateGroup visualStateGroup2 = new VisualStateGroup();
		VisualStateGroupList visualStateGroupList2 = new VisualStateGroupList();
		Setter setter35 = new Setter();
		Style style2 = new Style(typeof(Button));
		Setter setter36 = new Setter();
		Style style3 = new Style(typeof(TabBar));
		DynamicResourceExtension dynamicResourceExtension10 = new DynamicResourceExtension();
		Setter setter37 = new Setter();
		DynamicResourceExtension dynamicResourceExtension11 = new DynamicResourceExtension();
		Setter setter38 = new Setter();
		DynamicResourceExtension dynamicResourceExtension12 = new DynamicResourceExtension();
		Setter setter39 = new Setter();
		DynamicResourceExtension dynamicResourceExtension13 = new DynamicResourceExtension();
		Setter setter40 = new Setter();
		DynamicResourceExtension dynamicResourceExtension14 = new DynamicResourceExtension();
		Setter setter41 = new Setter();
		Setter setter42 = new Setter();
		DynamicResourceExtension dynamicResourceExtension15 = new DynamicResourceExtension();
		Setter setter43 = new Setter();
		DynamicResourceExtension dynamicResourceExtension16 = new DynamicResourceExtension();
		Setter setter44 = new Setter();
		Style style4 = new Style(typeof(Shell));
		Setter setter45 = new Setter();
		Setter setter46 = new Setter();
		Setter setter47 = new Setter();
		Style style5 = new Style(typeof(Label));
		Setter setter48 = new Setter();
		Setter setter49 = new Setter();
		Style style6 = new Style(typeof(Label));
		DynamicResourceExtension dynamicResourceExtension17 = new DynamicResourceExtension();
		Setter setter50 = new Setter();
		DynamicResourceExtension dynamicResourceExtension18 = new DynamicResourceExtension();
		Setter setter51 = new Setter();
		VisualState visualState5 = new VisualState();
		DynamicResourceExtension dynamicResourceExtension19 = new DynamicResourceExtension();
		Setter setter52 = new Setter();
		DynamicResourceExtension dynamicResourceExtension20 = new DynamicResourceExtension();
		Setter setter53 = new Setter();
		VisualState visualState6 = new VisualState();
		DynamicResourceExtension dynamicResourceExtension21 = new DynamicResourceExtension();
		Setter setter54 = new Setter();
		DynamicResourceExtension dynamicResourceExtension22 = new DynamicResourceExtension();
		Setter setter55 = new Setter();
		VisualState visualState7 = new VisualState();
		DynamicResourceExtension dynamicResourceExtension23 = new DynamicResourceExtension();
		Setter setter56 = new Setter();
		DynamicResourceExtension dynamicResourceExtension24 = new DynamicResourceExtension();
		Setter setter57 = new Setter();
		VisualState visualState8 = new VisualState();
		VisualStateGroup visualStateGroup3 = new VisualStateGroup();
		VisualStateGroupList visualStateGroupList3 = new VisualStateGroupList();
		Setter setter58 = new Setter();
		Style style7 = new Style(typeof(Switch));
		DynamicResourceExtension dynamicResourceExtension25 = new DynamicResourceExtension();
		Setter setter59 = new Setter();
		Setter setter60 = new Setter();
		Setter setter61 = new Setter();
		Style style8 = new Style(typeof(BoxView));
		DynamicResourceExtension dynamicResourceExtension26 = new DynamicResourceExtension();
		Setter setter62 = new Setter();
		Setter setter63 = new Setter();
		Setter setter64 = new Setter();
		Style style9 = new Style(typeof(BoxView));
		DynamicResourceExtension dynamicResourceExtension27 = new DynamicResourceExtension();
		Setter setter65 = new Setter();
		Setter setter66 = new Setter();
		Setter setter67 = new Setter();
		Setter setter68 = new Setter();
		Setter setter69 = new Setter();
		DynamicResourceExtension dynamicResourceExtension28 = new DynamicResourceExtension();
		Setter setter70 = new Setter();
		Setter setter71 = new Setter();
		Setter setter72 = new Setter();
		Setter setter73 = new Setter();
		Style style10 = new Style(typeof(Entry));
		DynamicResourceExtension dynamicResourceExtension29 = new DynamicResourceExtension();
		Setter setter74 = new Setter();
		Style style11 = new Style(typeof(ActivityIndicator));
		Setter setter75 = new Setter();
		Setter setter76 = new Setter();
		Setter setter77 = new Setter();
		DynamicResourceExtension dynamicResourceExtension30 = new DynamicResourceExtension();
		Setter setter78 = new Setter();
		Setter setter79 = new Setter();
		Style style12 = new Style(typeof(Frame));
		DynamicResourceExtension dynamicResourceExtension31 = new DynamicResourceExtension();
		Setter setter80 = new Setter();
		Setter setter81 = new Setter();
		Setter setter82 = new Setter();
		Setter setter83 = new Setter();
		Setter setter84 = new Setter();
		Setter setter85 = new Setter();
		Style style13 = new Style(typeof(Frame));
		ResourceDictionary resourceDictionary = new ResourceDictionary();
		App app;
		NameScope value2 = (NameScope)(NameScope.GetNameScope(app = this) ?? new NameScope());
		NameScope.SetNameScope(app, value2);
		NameScope nameScope = new NameScope();
		NameScope nameScope2 = new NameScope();
		NameScope nameScope3 = new NameScope();
		NameScope nameScope4 = new NameScope();
		NameScope nameScope5 = new NameScope();
		NameScope nameScope6 = new NameScope();
		NameScope nameScope7 = new NameScope();
		NameScope nameScope8 = new NameScope();
		NameScope nameScope9 = new NameScope();
		NameScope nameScope10 = new NameScope();
		NameScope nameScope11 = new NameScope();
		NameScope nameScope12 = new NameScope();
		NameScope nameScope13;
		((INameScope)(nameScope13 = new NameScope())).RegisterName("CommonStates", (object)visualStateGroup);
		((INameScope)nameScope13).RegisterName("Normal", (object)visualState);
		((INameScope)nameScope13).RegisterName("Disabled", (object)visualState2);
		NameScope nameScope14 = new NameScope();
		NameScope nameScope15 = new NameScope();
		NameScope nameScope16 = new NameScope();
		NameScope nameScope17 = new NameScope();
		NameScope nameScope18 = new NameScope();
		NameScope nameScope19 = new NameScope();
		NameScope nameScope20 = new NameScope();
		NameScope nameScope21 = new NameScope();
		NameScope nameScope22 = new NameScope();
		NameScope nameScope23 = new NameScope();
		NameScope nameScope24 = new NameScope();
		NameScope nameScope25 = new NameScope();
		NameScope nameScope26 = new NameScope();
		NameScope nameScope27;
		((INameScope)(nameScope27 = new NameScope())).RegisterName("CommonStates", (object)visualStateGroup2);
		((INameScope)nameScope27).RegisterName("Normal", (object)visualState3);
		((INameScope)nameScope27).RegisterName("Disabled", (object)visualState4);
		NameScope nameScope28 = new NameScope();
		NameScope nameScope29 = new NameScope();
		NameScope nameScope30 = new NameScope();
		NameScope nameScope31 = new NameScope();
		NameScope nameScope32 = new NameScope();
		NameScope nameScope33 = new NameScope();
		NameScope nameScope34 = new NameScope();
		NameScope nameScope35 = new NameScope();
		NameScope nameScope36 = new NameScope();
		NameScope nameScope37 = new NameScope();
		NameScope nameScope38 = new NameScope();
		NameScope nameScope39 = new NameScope();
		NameScope nameScope40 = new NameScope();
		NameScope nameScope41 = new NameScope();
		NameScope nameScope42 = new NameScope();
		NameScope nameScope43 = new NameScope();
		NameScope nameScope44 = new NameScope();
		NameScope nameScope45;
		((INameScope)(nameScope45 = new NameScope())).RegisterName("CommonStates", (object)visualStateGroup3);
		((INameScope)nameScope45).RegisterName("Normal", (object)visualState5);
		((INameScope)nameScope45).RegisterName("Disabled", (object)visualState6);
		((INameScope)nameScope45).RegisterName("On", (object)visualState7);
		((INameScope)nameScope45).RegisterName("Off", (object)visualState8);
		NameScope nameScope46 = new NameScope();
		NameScope nameScope47 = new NameScope();
		NameScope nameScope48 = new NameScope();
		NameScope nameScope49 = new NameScope();
		NameScope nameScope50 = new NameScope();
		NameScope nameScope51 = new NameScope();
		NameScope nameScope52 = new NameScope();
		NameScope nameScope53 = new NameScope();
		NameScope nameScope54 = new NameScope();
		NameScope nameScope55 = new NameScope();
		NameScope nameScope56 = new NameScope();
		NameScope nameScope57 = new NameScope();
		NameScope nameScope58 = new NameScope();
		NameScope nameScope59 = new NameScope();
		NameScope nameScope60 = new NameScope();
		NameScope nameScope61 = new NameScope();
		NameScope nameScope62 = new NameScope();
		NameScope nameScope63 = new NameScope();
		NameScope nameScope64 = new NameScope();
		NameScope nameScope65 = new NameScope();
		NameScope nameScope66 = new NameScope();
		NameScope nameScope67 = new NameScope();
		NameScope nameScope68 = new NameScope();
		NameScope nameScope69 = new NameScope();
		NameScope nameScope70 = new NameScope();
		NameScope nameScope71 = new NameScope();
		NameScope nameScope72 = new NameScope();
		app.Resources = resourceDictionary;
		resourceDictionary.Add("iconEdit", value);
		setter.Property = Button.CornerRadiusProperty;
		setter.Value = "17";
		setter.Value = 17;
		style.Setters.Add(setter);
		setter2.Property = Button.FontSizeProperty;
		setter2.Value = "18";
		setter2.Value = 18.0;
		style.Setters.Add(setter2);
		setter3.Property = VisualElement.MinimumHeightRequestProperty;
		setter3.Value = "45";
		setter3.Value = 45.0;
		style.Setters.Add(setter3);
		setter4.Property = View.MarginProperty;
		setter4.Value = "0";
		setter4.Value = new Thickness(0.0);
		style.Setters.Add(setter4);
		setter5.Property = Button.PaddingProperty;
		setter5.Value = "5";
		setter5.Value = new Thickness(5.0);
		style.Setters.Add(setter5);
		setter6.Property = VisualElement.BackgroundProperty;
		dynamicResourceExtension.Key = "Primary50";
		XamlServiceProvider xamlServiceProvider = new XamlServiceProvider();
		xamlServiceProvider.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(23, 25)));
		DynamicResource value3 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension).ProvideValue((IServiceProvider)xamlServiceProvider);
		setter6.Value = value3;
		style.Setters.Add(setter6);
		setter7.Property = Button.TextColorProperty;
		setter7.Value = "White";
		setter7.Value = Colors.White;
		style.Setters.Add(setter7);
		setter8.Property = View.VerticalOptionsProperty;
		setter8.Value = "CenterAndExpand";
		setter8.Value = LayoutOptions.CenterAndExpand;
		style.Setters.Add(setter8);
		setter9.Property = Button.FontFamilyProperty;
		setter9.Value = "Roboto-Bold";
		setter9.Value = "Roboto-Bold";
		style.Setters.Add(setter9);
		setter10.Property = Button.LineBreakModeProperty;
		setter10.Value = "TailTruncation";
		setter10.Value = LineBreakMode.TailTruncation;
		style.Setters.Add(setter10);
		setter11.Property = Button.FontAttributesProperty;
		setter11.Value = "Bold";
		setter11.Value = FontAttributes.Bold;
		style.Setters.Add(setter11);
		setter17.Property = VisualStateManager.VisualStateGroupsProperty;
		visualStateGroup.Name = "CommonStates";
		visualState.Name = "Normal";
		setter12.Property = VisualElement.BackgroundProperty;
		dynamicResourceExtension2.Key = "Primary50";
		XamlServiceProvider xamlServiceProvider2 = new XamlServiceProvider();
		xamlServiceProvider2.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(40, 45)));
		DynamicResource value4 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension2).ProvideValue((IServiceProvider)xamlServiceProvider2);
		setter12.Value = value4;
		visualState.Setters.Add(setter12);
		setter13.Property = Button.TextColorProperty;
		dynamicResourceExtension3.Key = "Default10";
		XamlServiceProvider xamlServiceProvider3 = new XamlServiceProvider();
		xamlServiceProvider3.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(42, 45)));
		DynamicResource value5 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension3).ProvideValue((IServiceProvider)xamlServiceProvider3);
		setter13.Value = value5;
		visualState.Setters.Add(setter13);
		visualStateGroup.States.Add(visualState);
		visualState2.Name = "Disabled";
		setter14.Property = VisualElement.BackgroundProperty;
		dynamicResourceExtension4.Key = "Default40";
		XamlServiceProvider xamlServiceProvider4 = new XamlServiceProvider();
		xamlServiceProvider4.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(48, 45)));
		DynamicResource value6 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension4).ProvideValue((IServiceProvider)xamlServiceProvider4);
		setter14.Value = value6;
		visualState2.Setters.Add(setter14);
		setter15.Property = Button.TextColorProperty;
		dynamicResourceExtension5.Key = "Default10";
		XamlServiceProvider xamlServiceProvider5 = new XamlServiceProvider();
		xamlServiceProvider5.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(50, 45)));
		DynamicResource value7 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension5).ProvideValue((IServiceProvider)xamlServiceProvider5);
		setter15.Value = value7;
		visualState2.Setters.Add(setter15);
		setter16.Property = VisualElement.OpacityProperty;
		setter16.Value = "0.5";
		setter16.Value = 0.5;
		visualState2.Setters.Add(setter16);
		visualStateGroup.States.Add(visualState2);
		visualStateGroupList.Add(visualStateGroup);
		setter17.Value = visualStateGroupList;
		style.Setters.Add(setter17);
		resourceDictionary.Add("PrimaryButtonStyle", style);
		setter18.Property = Button.CornerRadiusProperty;
		setter18.Value = "17";
		setter18.Value = 17;
		style2.Setters.Add(setter18);
		setter19.Property = Button.FontSizeProperty;
		setter19.Value = "18";
		setter19.Value = 18.0;
		style2.Setters.Add(setter19);
		setter20.Property = VisualElement.MinimumHeightRequestProperty;
		setter20.Value = "45";
		setter20.Value = 45.0;
		style2.Setters.Add(setter20);
		setter21.Property = View.MarginProperty;
		setter21.Value = "0";
		setter21.Value = new Thickness(0.0);
		style2.Setters.Add(setter21);
		setter22.Property = Button.PaddingProperty;
		setter22.Value = "5";
		setter22.Value = new Thickness(5.0);
		style2.Setters.Add(setter22);
		setter23.Property = View.VerticalOptionsProperty;
		setter23.Value = "CenterAndExpand";
		setter23.Value = LayoutOptions.CenterAndExpand;
		style2.Setters.Add(setter23);
		setter24.Property = Button.FontFamilyProperty;
		setter24.Value = "Roboto-Bold";
		setter24.Value = "Roboto-Bold";
		style2.Setters.Add(setter24);
		setter25.Property = Button.FontAttributesProperty;
		setter25.Value = "Bold";
		setter25.Value = FontAttributes.Bold;
		style2.Setters.Add(setter25);
		setter26.Property = Button.BorderColorProperty;
		dynamicResourceExtension6.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider6 = new XamlServiceProvider();
		xamlServiceProvider6.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(79, 25)));
		DynamicResource value8 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension6).ProvideValue((IServiceProvider)xamlServiceProvider6);
		setter26.Value = value8;
		style2.Setters.Add(setter26);
		setter27.Property = VisualElement.BackgroundColorProperty;
		setter27.Value = "Transparent";
		setter27.Value = Colors.Transparent;
		style2.Setters.Add(setter27);
		setter28.Property = Button.BorderWidthProperty;
		setter28.Value = "1";
		setter28.Value = 1.0;
		style2.Setters.Add(setter28);
		setter29.Property = Button.LineBreakModeProperty;
		setter29.Value = "TailTruncation";
		setter29.Value = LineBreakMode.TailTruncation;
		style2.Setters.Add(setter29);
		setter35.Property = VisualStateManager.VisualStateGroupsProperty;
		visualStateGroup2.Name = "CommonStates";
		visualState3.Name = "Normal";
		setter30.Property = Button.TextColorProperty;
		dynamicResourceExtension7.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider7 = new XamlServiceProvider();
		xamlServiceProvider7.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(92, 45)));
		DynamicResource value9 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension7).ProvideValue((IServiceProvider)xamlServiceProvider7);
		setter30.Value = value9;
		visualState3.Setters.Add(setter30);
		setter31.Property = VisualElement.BackgroundProperty;
		setter31.Value = "Transparent";
		setter31.Value = Brush.Transparent;
		visualState3.Setters.Add(setter31);
		visualStateGroup2.States.Add(visualState3);
		visualState4.Name = "Disabled";
		setter32.Property = Button.TextColorProperty;
		dynamicResourceExtension8.Key = "Default10";
		XamlServiceProvider xamlServiceProvider8 = new XamlServiceProvider();
		xamlServiceProvider8.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(100, 45)));
		DynamicResource value10 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension8).ProvideValue((IServiceProvider)xamlServiceProvider8);
		setter32.Value = value10;
		visualState4.Setters.Add(setter32);
		setter33.Property = VisualElement.BackgroundProperty;
		dynamicResourceExtension9.Key = "BorderBtnOutline";
		XamlServiceProvider xamlServiceProvider9 = new XamlServiceProvider();
		xamlServiceProvider9.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(102, 45)));
		DynamicResource value11 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension9).ProvideValue((IServiceProvider)xamlServiceProvider9);
		setter33.Value = value11;
		visualState4.Setters.Add(setter33);
		setter34.Property = VisualElement.OpacityProperty;
		setter34.Value = "0.5";
		setter34.Value = 0.5;
		visualState4.Setters.Add(setter34);
		visualStateGroup2.States.Add(visualState4);
		visualStateGroupList2.Add(visualStateGroup2);
		setter35.Value = visualStateGroupList2;
		style2.Setters.Add(setter35);
		resourceDictionary.Add("PrimaryOutlineButtonStyle", style2);
		setter36.Property = VisualElement.AnchorYProperty;
		setter36.Value = "100";
		setter36.Value = 100.0;
		style3.Setters.Add(setter36);
		resourceDictionary.Add("PrimaryTabBarStyle", style3);
		style4.ApplyToDerivedTypes = true;
		setter37.Property = Shell.BackgroundColorProperty;
		dynamicResourceExtension10.Key = "Background";
		XamlServiceProvider xamlServiceProvider10 = new XamlServiceProvider();
		xamlServiceProvider10.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(122, 25)));
		DynamicResource value12 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension10).ProvideValue((IServiceProvider)xamlServiceProvider10);
		setter37.Value = value12;
		style4.Setters.Add(setter37);
		setter38.Property = Shell.ForegroundColorProperty;
		dynamicResourceExtension11.Key = "TitleTabBar";
		XamlServiceProvider xamlServiceProvider11 = new XamlServiceProvider();
		xamlServiceProvider11.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(124, 25)));
		DynamicResource value13 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension11).ProvideValue((IServiceProvider)xamlServiceProvider11);
		setter38.Value = value13;
		style4.Setters.Add(setter38);
		setter39.Property = Shell.TitleColorProperty;
		dynamicResourceExtension12.Key = "TitleTabBar";
		XamlServiceProvider xamlServiceProvider12 = new XamlServiceProvider();
		xamlServiceProvider12.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(126, 25)));
		DynamicResource value14 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension12).ProvideValue((IServiceProvider)xamlServiceProvider12);
		setter39.Value = value14;
		style4.Setters.Add(setter39);
		setter40.Property = Shell.DisabledColorProperty;
		dynamicResourceExtension13.Key = "Default30";
		XamlServiceProvider xamlServiceProvider13 = new XamlServiceProvider();
		xamlServiceProvider13.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(128, 25)));
		DynamicResource value15 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension13).ProvideValue((IServiceProvider)xamlServiceProvider13);
		setter40.Value = value15;
		style4.Setters.Add(setter40);
		setter41.Property = Shell.UnselectedColorProperty;
		dynamicResourceExtension14.Key = "Primary30";
		XamlServiceProvider xamlServiceProvider14 = new XamlServiceProvider();
		xamlServiceProvider14.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(130, 25)));
		DynamicResource value16 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension14).ProvideValue((IServiceProvider)xamlServiceProvider14);
		setter41.Value = value16;
		style4.Setters.Add(setter41);
		setter42.Property = Shell.NavBarHasShadowProperty;
		setter42.Value = "False";
		setter42.Value = false;
		style4.Setters.Add(setter42);
		setter43.Property = Shell.TabBarForegroundColorProperty;
		dynamicResourceExtension15.Key = "Primary50";
		XamlServiceProvider xamlServiceProvider15 = new XamlServiceProvider();
		xamlServiceProvider15.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(134, 25)));
		DynamicResource value17 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension15).ProvideValue((IServiceProvider)xamlServiceProvider15);
		setter43.Value = value17;
		style4.Setters.Add(setter43);
		setter44.Property = Shell.BackButtonBehaviorProperty;
		dynamicResourceExtension16.Key = "Default100";
		XamlServiceProvider xamlServiceProvider16 = new XamlServiceProvider();
		xamlServiceProvider16.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(136, 25)));
		DynamicResource value18 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension16).ProvideValue((IServiceProvider)xamlServiceProvider16);
		setter44.Value = value18;
		style4.Setters.Add(setter44);
		resourceDictionary.Add(style4);
		setter45.Property = Label.FontFamilyProperty;
		setter45.Value = "Roboto";
		setter45.Value = "Roboto";
		style5.Setters.Add(setter45);
		setter46.Property = Label.LineBreakModeProperty;
		setter46.Value = "WordWrap";
		setter46.Value = LineBreakMode.WordWrap;
		style5.Setters.Add(setter46);
		setter47.Property = Label.MaxLinesProperty;
		setter47.Value = "5";
		setter47.Value = 5;
		style5.Setters.Add(setter47);
		resourceDictionary.Add(style5);
		setter48.Property = Label.FontFamilyProperty;
		setter48.Value = "BroxelIcons";
		setter48.Value = "BroxelIcons";
		style6.Setters.Add(setter48);
		setter49.Property = Label.FontSizeProperty;
		setter49.Value = "24";
		setter49.Value = 24.0;
		style6.Setters.Add(setter49);
		resourceDictionary.Add("BroxelIcons", style6);
		setter50.Property = Switch.OnColorProperty;
		dynamicResourceExtension17.Key = "Primary50";
		XamlServiceProvider xamlServiceProvider17 = new XamlServiceProvider();
		xamlServiceProvider17.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(158, 25)));
		DynamicResource value19 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension17).ProvideValue((IServiceProvider)xamlServiceProvider17);
		setter50.Value = value19;
		style7.Setters.Add(setter50);
		setter51.Property = Switch.ThumbColorProperty;
		dynamicResourceExtension18.Key = "Default10";
		XamlServiceProvider xamlServiceProvider18 = new XamlServiceProvider();
		xamlServiceProvider18.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(160, 25)));
		DynamicResource value20 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension18).ProvideValue((IServiceProvider)xamlServiceProvider18);
		setter51.Value = value20;
		style7.Setters.Add(setter51);
		setter58.Property = VisualStateManager.VisualStateGroupsProperty;
		visualStateGroup3.Name = "CommonStates";
		visualState5.Name = "Normal";
		visualStateGroup3.States.Add(visualState5);
		visualState6.Name = "Disabled";
		setter52.Property = Switch.OnColorProperty;
		dynamicResourceExtension19.Key = "Default40";
		XamlServiceProvider xamlServiceProvider19 = new XamlServiceProvider();
		xamlServiceProvider19.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(168, 45)));
		DynamicResource value21 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension19).ProvideValue((IServiceProvider)xamlServiceProvider19);
		setter52.Value = value21;
		visualState6.Setters.Add(setter52);
		setter53.Property = Switch.ThumbColorProperty;
		dynamicResourceExtension20.Key = "Default20";
		XamlServiceProvider xamlServiceProvider20 = new XamlServiceProvider();
		xamlServiceProvider20.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(170, 45)));
		DynamicResource value22 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension20).ProvideValue((IServiceProvider)xamlServiceProvider20);
		setter53.Value = value22;
		visualState6.Setters.Add(setter53);
		visualStateGroup3.States.Add(visualState6);
		visualState7.Name = "On";
		setter54.Property = Switch.OnColorProperty;
		dynamicResourceExtension21.Key = "Default20";
		XamlServiceProvider xamlServiceProvider21 = new XamlServiceProvider();
		xamlServiceProvider21.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(176, 45)));
		DynamicResource value23 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension21).ProvideValue((IServiceProvider)xamlServiceProvider21);
		setter54.Value = value23;
		visualState7.Setters.Add(setter54);
		setter55.Property = Switch.ThumbColorProperty;
		dynamicResourceExtension22.Key = "Primary50";
		XamlServiceProvider xamlServiceProvider22 = new XamlServiceProvider();
		xamlServiceProvider22.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(178, 45)));
		DynamicResource value24 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension22).ProvideValue((IServiceProvider)xamlServiceProvider22);
		setter55.Value = value24;
		visualState7.Setters.Add(setter55);
		visualStateGroup3.States.Add(visualState7);
		visualState8.Name = "Off";
		setter56.Property = Switch.OnColorProperty;
		dynamicResourceExtension23.Key = "Default20";
		XamlServiceProvider xamlServiceProvider23 = new XamlServiceProvider();
		xamlServiceProvider23.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(184, 45)));
		DynamicResource value25 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension23).ProvideValue((IServiceProvider)xamlServiceProvider23);
		setter56.Value = value25;
		visualState8.Setters.Add(setter56);
		setter57.Property = Switch.ThumbColorProperty;
		dynamicResourceExtension24.Key = "Primary50";
		XamlServiceProvider xamlServiceProvider24 = new XamlServiceProvider();
		xamlServiceProvider24.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(186, 45)));
		DynamicResource value26 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension24).ProvideValue((IServiceProvider)xamlServiceProvider24);
		setter57.Value = value26;
		visualState8.Setters.Add(setter57);
		visualStateGroup3.States.Add(visualState8);
		visualStateGroupList3.Add(visualStateGroup3);
		setter58.Value = visualStateGroupList3;
		style7.Setters.Add(setter58);
		resourceDictionary.Add("SwitchPrimaryStyle", style7);
		setter59.Property = BoxView.ColorProperty;
		dynamicResourceExtension25.Key = "Default40";
		XamlServiceProvider xamlServiceProvider25 = new XamlServiceProvider();
		xamlServiceProvider25.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(197, 25)));
		DynamicResource value27 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension25).ProvideValue((IServiceProvider)xamlServiceProvider25);
		setter59.Value = value27;
		style8.Setters.Add(setter59);
		setter60.Property = VisualElement.HeightRequestProperty;
		setter60.Value = "1";
		setter60.Value = 1.0;
		style8.Setters.Add(setter60);
		setter61.Property = View.MarginProperty;
		setter61.Value = "20,0,0,0";
		setter61.Value = new Thickness(20.0, 0.0, 0.0, 0.0);
		style8.Setters.Add(setter61);
		resourceDictionary.Add("LineStyle", style8);
		setter62.Property = BoxView.ColorProperty;
		dynamicResourceExtension26.Key = "Default20";
		XamlServiceProvider xamlServiceProvider26 = new XamlServiceProvider();
		xamlServiceProvider26.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(207, 25)));
		DynamicResource value28 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension26).ProvideValue((IServiceProvider)xamlServiceProvider26);
		setter62.Value = value28;
		style9.Setters.Add(setter62);
		setter63.Property = VisualElement.HeightRequestProperty;
		setter63.Value = "1";
		setter63.Value = 1.0;
		style9.Setters.Add(setter63);
		setter64.Property = View.MarginProperty;
		setter64.Value = "20,0,0,0";
		setter64.Value = new Thickness(20.0, 0.0, 0.0, 0.0);
		style9.Setters.Add(setter64);
		resourceDictionary.Add("LineHeaderStyle", style9);
		setter65.Property = Entry.TextColorProperty;
		dynamicResourceExtension27.Key = "Default100";
		XamlServiceProvider xamlServiceProvider27 = new XamlServiceProvider();
		xamlServiceProvider27.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(216, 25)));
		DynamicResource value29 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension27).ProvideValue((IServiceProvider)xamlServiceProvider27);
		setter65.Value = value29;
		style10.Setters.Add(setter65);
		setter66.Property = VisualElement.BackgroundColorProperty;
		setter66.Value = "Transparent";
		setter66.Value = Colors.Transparent;
		style10.Setters.Add(setter66);
		setter67.Property = Entry.FontFamilyProperty;
		setter67.Value = "Roboto-Regular";
		setter67.Value = "Roboto-Regular";
		style10.Setters.Add(setter67);
		setter68.Property = Entry.FontSizeProperty;
		setter68.Value = "16";
		setter68.Value = 16.0;
		style10.Setters.Add(setter68);
		setter69.Property = VisualElement.MinimumHeightRequestProperty;
		setter69.Value = "45";
		setter69.Value = 45.0;
		style10.Setters.Add(setter69);
		setter70.Property = Entry.PlaceholderColorProperty;
		dynamicResourceExtension28.Key = "Default60";
		XamlServiceProvider xamlServiceProvider28 = new XamlServiceProvider();
		xamlServiceProvider28.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(226, 25)));
		DynamicResource value30 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension28).ProvideValue((IServiceProvider)xamlServiceProvider28);
		setter70.Value = value30;
		style10.Setters.Add(setter70);
		setter71.Property = View.HorizontalOptionsProperty;
		setter71.Value = "FillAndExpand";
		setter71.Value = LayoutOptions.FillAndExpand;
		style10.Setters.Add(setter71);
		setter72.Property = View.VerticalOptionsProperty;
		setter72.Value = "Center";
		setter72.Value = LayoutOptions.Center;
		style10.Setters.Add(setter72);
		setter73.Property = View.MarginProperty;
		setter73.Value = "0";
		setter73.Value = new Thickness(0.0);
		style10.Setters.Add(setter73);
		resourceDictionary.Add(style10);
		setter74.Property = ActivityIndicator.ColorProperty;
		dynamicResourceExtension29.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider29 = new XamlServiceProvider();
		xamlServiceProvider29.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(237, 25)));
		DynamicResource value31 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension29).ProvideValue((IServiceProvider)xamlServiceProvider29);
		setter74.Value = value31;
		style11.Setters.Add(setter74);
		resourceDictionary.Add(style11);
		setter75.Property = Frame.CornerRadiusProperty;
		setter75.Value = "15";
		setter75.Value = 15f;
		style12.Setters.Add(setter75);
		setter76.Property = TemplatedView.PaddingProperty;
		setter76.Value = "0";
		setter76.Value = new Thickness(0.0);
		style12.Setters.Add(setter76);
		setter77.Property = VisualElement.BackgroundColorProperty;
		setter77.Value = "Transparent";
		setter77.Value = Colors.Transparent;
		style12.Setters.Add(setter77);
		setter78.Property = Frame.BorderColorProperty;
		dynamicResourceExtension30.Key = "Default30";
		XamlServiceProvider xamlServiceProvider30 = new XamlServiceProvider();
		xamlServiceProvider30.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(248, 25)));
		DynamicResource value32 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension30).ProvideValue((IServiceProvider)xamlServiceProvider30);
		setter78.Value = value32;
		style12.Setters.Add(setter78);
		setter79.Property = Frame.HasShadowProperty;
		setter79.Value = "True";
		setter79.Value = true;
		style12.Setters.Add(setter79);
		resourceDictionary.Add(style12);
		setter80.Property = VisualElement.BackgroundProperty;
		dynamicResourceExtension31.Key = "Primary10";
		XamlServiceProvider xamlServiceProvider31 = new XamlServiceProvider();
		xamlServiceProvider31.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(256, 25)));
		DynamicResource value33 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension31).ProvideValue((IServiceProvider)xamlServiceProvider31);
		setter80.Value = value33;
		style13.Setters.Add(setter80);
		setter81.Property = Frame.CornerRadiusProperty;
		setter81.Value = "15";
		setter81.Value = 15f;
		style13.Setters.Add(setter81);
		setter82.Property = TemplatedView.PaddingProperty;
		setter82.Value = "0";
		setter82.Value = new Thickness(0.0);
		style13.Setters.Add(setter82);
		setter83.Property = VisualElement.BackgroundColorProperty;
		setter83.Value = "Transparent";
		setter83.Value = Colors.Transparent;
		style13.Setters.Add(setter83);
		setter84.Property = Frame.BorderColorProperty;
		setter84.Value = "Transparent";
		setter84.Value = Colors.Transparent;
		style13.Setters.Add(setter84);
		setter85.Property = Frame.HasShadowProperty;
		setter85.Value = "False";
		setter85.Value = false;
		style13.Setters.Add(setter85);
		resourceDictionary.Add("FrameDetailStyle", style13);
		app.Resources = resourceDictionary;
	}
}
