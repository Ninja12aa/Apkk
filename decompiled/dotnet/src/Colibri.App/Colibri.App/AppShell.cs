using System;
using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Threading.Tasks;
using Colibri.App.Features.Home;
using Colibri.App.Features.Movements;
using Colibri.App.Features.Pockets;
using Colibri.App.Features.Profile;
using Colibri.App.Features.Profile.UserInfo;
using Colibri.App.ViewModels.Home;
using Microsoft.Maui;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Controls.Internals;
using Microsoft.Maui.Controls.Xaml;
using Microsoft.Maui.Controls.Xaml.Internals;

namespace Colibri.App;

[XamlFilePath("AppShell.xaml")]
public class AppShell : Shell
{
	private bool _blockTabs;

	private bool _isNavigating;

	public AppShell()
	{
		InitializeComponent();
		HomePageViewModel.BlockTabsEvent += BlockTabs;
		Routing.RegisterRoute("GenericWebViewPage", typeof(GenericWebViewPage));
		Routing.RegisterRoute("ExpenseVerificationPage", typeof(ExpenseVerificationPage));
		Routing.RegisterRoute("SecurityPage", typeof(SecurityPage));
		Routing.RegisterRoute("ConfirmUserDataPage", typeof(ConfirmUserDataPage));
		Routing.RegisterRoute("UpdateUserDataPage", typeof(UpdateUserDataPage));
		Routing.RegisterRoute("PocketPage", typeof(PocketPage));
		Routing.RegisterRoute("MyPocketsPage", typeof(MyPocketsPage));
	}

	private void BlockTabs(bool block)
	{
		_blockTabs = block;
	}

	protected override async void OnNavigating(ShellNavigatingEventArgs args)
	{
		if (_isNavigating)
		{
			args.Cancel();
			return;
		}
		_isNavigating = true;
		if (_blockTabs && args.Target.Location.OriginalString == "//MyCards")
		{
			args.Cancel();
			_isNavigating = false;
		}
		else
		{
			base.OnNavigating(args);
			await Task.Delay(300);
			_isNavigating = false;
		}
	}

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private void InitializeComponent()
	{
		DynamicResourceExtension dynamicResourceExtension = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension2 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension3 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension4 = new DynamicResourceExtension();
		DataTemplate value = new DataTemplate(typeof(HomePage));
		ShellContent shellContent = new ShellContent();
		Tab tab = new Tab();
		DynamicResourceExtension dynamicResourceExtension5 = new DynamicResourceExtension();
		DataTemplate value2 = new DataTemplate(typeof(MyCardsPage));
		ShellContent shellContent2 = new ShellContent();
		Tab tab2 = new Tab();
		DynamicResourceExtension dynamicResourceExtension6 = new DynamicResourceExtension();
		DataTemplate value3 = new DataTemplate(typeof(MenuPage));
		ShellContent shellContent3 = new ShellContent();
		Tab tab3 = new Tab();
		TabBar tabBar = new TabBar();
		AppShell appShell;
		NameScope value4 = (NameScope)(NameScope.GetNameScope(appShell = this) ?? new NameScope());
		NameScope.SetNameScope(appShell, value4);
		tabBar.transientNamescope = value4;
		tab.transientNamescope = value4;
		shellContent.transientNamescope = value4;
		tab2.transientNamescope = value4;
		shellContent2.transientNamescope = value4;
		tab3.transientNamescope = value4;
		shellContent3.transientNamescope = value4;
		appShell.SetValue(Shell.FlyoutBehaviorProperty, FlyoutBehavior.Disabled);
		dynamicResourceExtension.Key = "Default10";
		XamlServiceProvider xamlServiceProvider = new XamlServiceProvider();
		xamlServiceProvider.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(7, 5)));
		DynamicResource dynamicResource = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension).ProvideValue((IServiceProvider)xamlServiceProvider);
		((IDynamicResourceHandler)appShell).SetDynamicResource(Shell.TabBarBackgroundColorProperty, dynamicResource.Key);
		dynamicResourceExtension2.Key = "TitleTabBar";
		XamlServiceProvider xamlServiceProvider2 = new XamlServiceProvider();
		xamlServiceProvider2.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(8, 5)));
		DynamicResource dynamicResource2 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension2).ProvideValue((IServiceProvider)xamlServiceProvider2);
		((IDynamicResourceHandler)appShell).SetDynamicResource(Shell.TabBarTitleColorProperty, dynamicResource2.Key);
		dynamicResourceExtension3.Key = "UnSelectTabBar";
		XamlServiceProvider xamlServiceProvider3 = new XamlServiceProvider();
		xamlServiceProvider3.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(9, 5)));
		DynamicResource dynamicResource3 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension3).ProvideValue((IServiceProvider)xamlServiceProvider3);
		((IDynamicResourceHandler)appShell).SetDynamicResource(Shell.TabBarUnselectedColorProperty, dynamicResource3.Key);
		dynamicResourceExtension4.Key = "TBTH";
		XamlServiceProvider xamlServiceProvider4 = new XamlServiceProvider();
		xamlServiceProvider4.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(12, 14)));
		DynamicResource dynamicResource4 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension4).ProvideValue((IServiceProvider)xamlServiceProvider4);
		((IDynamicResourceHandler)tab).SetDynamicResource(BaseShellItem.TitleProperty, dynamicResource4.Key);
		tab.SetValue(BaseShellItem.IconProperty, ImageSource.FromFile("home"));
		shellContent.Route = "Home";
		shellContent.SetValue(ShellContent.ContentTemplateProperty, value);
		((ICollection<ShellContent>)tab.GetValue(ShellSection.ItemsProperty)).Add(shellContent);
		((ICollection<ShellSection>)tabBar.GetValue(ShellItem.ItemsProperty)).Add((ShellSection)tab);
		dynamicResourceExtension5.Key = "TBTC";
		XamlServiceProvider xamlServiceProvider5 = new XamlServiceProvider();
		xamlServiceProvider5.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(15, 14)));
		DynamicResource dynamicResource5 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension5).ProvideValue((IServiceProvider)xamlServiceProvider5);
		((IDynamicResourceHandler)tab2).SetDynamicResource(BaseShellItem.TitleProperty, dynamicResource5.Key);
		tab2.SetValue(BaseShellItem.IconProperty, ImageSource.FromFile("cards"));
		shellContent2.Route = "MyCards";
		shellContent2.SetValue(ShellContent.ContentTemplateProperty, value2);
		((ICollection<ShellContent>)tab2.GetValue(ShellSection.ItemsProperty)).Add(shellContent2);
		((ICollection<ShellSection>)tabBar.GetValue(ShellItem.ItemsProperty)).Add((ShellSection)tab2);
		dynamicResourceExtension6.Key = "TBTP";
		XamlServiceProvider xamlServiceProvider6 = new XamlServiceProvider();
		xamlServiceProvider6.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(18, 14)));
		DynamicResource dynamicResource6 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension6).ProvideValue((IServiceProvider)xamlServiceProvider6);
		((IDynamicResourceHandler)tab3).SetDynamicResource(BaseShellItem.TitleProperty, dynamicResource6.Key);
		tab3.SetValue(BaseShellItem.IconProperty, ImageSource.FromFile("profile"));
		shellContent3.Route = "Menu";
		shellContent3.SetValue(ShellContent.ContentTemplateProperty, value3);
		((ICollection<ShellContent>)tab3.GetValue(ShellSection.ItemsProperty)).Add(shellContent3);
		((ICollection<ShellSection>)tabBar.GetValue(ShellItem.ItemsProperty)).Add((ShellSection)tab3);
		((ICollection<ShellItem>)appShell.GetValue(Shell.ItemsProperty)).Add((ShellItem)tabBar);
	}
}
