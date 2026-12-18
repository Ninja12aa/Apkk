using System;
using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Diagnostics.CodeAnalysis;
using System.Linq;
using System.Reflection;
using System.Runtime.CompilerServices;
using System.Threading.Tasks;
using Colibri.App.Controls;
using Colibri.App.Controls.Label;
using Colibri.App.Models.Controls;
using Colibri.App.Models.Home;
using Colibri.App.ViewModels.Home;
using CommunityToolkit.Maui.Converters;
using Microsoft.Maui;
using Microsoft.Maui.ApplicationModel;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Controls.Internals;
using Microsoft.Maui.Controls.Xaml;
using Microsoft.Maui.Controls.Xaml.Internals;

namespace Colibri.App.Features.Home;

[XamlFilePath("Features/Home/MovementsPage.xaml")]
public class MovementsPage : BasePage
{
	[CompilerGenerated]
	private sealed class _003CInitializeComponent_003E_anonXamlCDataTemplate_4
	{
		internal object[] parentValues;

		internal MovementsPage root;

		internal NameScope _scope0;

		internal NameScope _scope1;

		internal NameScope _scope2;

		internal NameScope _scope3;

		internal NameScope _scope4;

		internal NameScope _scope5;

		internal NameScope _scope6;

		internal NameScope _scope7;

		internal NameScope _scope8;

		internal NameScope _scope9;

		internal NameScope _scope10;

		internal NameScope _scope11;

		internal NameScope _scope12;

		internal NameScope _scope13;

		internal NameScope _scope14;

		internal NameScope _scope15;

		internal NameScope _scope16;

		internal NameScope _scope17;

		internal NameScope _scope18;

		internal NameScope _scope19;

		internal NameScope _scope20;

		internal NameScope _scope21;

		internal NameScope _scope22;

		internal NameScope _scope23;

		internal NameScope _scope24;

		internal NameScope _scope25;

		internal NameScope _scope26;

		internal NameScope _scope27;

		internal NameScope _scope28;

		internal NameScope _scope29;

		internal NameScope _scope30;

		internal NameScope _scope31;

		internal NameScope _scope32;

		internal NameScope _scope33;

		internal NameScope _scope34;

		internal NameScope _scope35;

		internal NameScope _scope36;

		internal NameScope _scope37;

		internal NameScope _scope38;

		internal NameScope _scope39;

		internal NameScope _scope40;

		internal NameScope _scope41;

		internal NameScope _scope42;

		internal NameScope _scope43;

		internal NameScope _scope44;

		internal NameScope _scope45;

		internal NameScope _scope46;

		internal NameScope _scope47;

		internal NameScope _scope48;

		internal NameScope _scope49;

		internal NameScope _scope50;

		internal NameScope _scope51;

		internal NameScope _scope52;

		internal NameScope _scope53;

		internal NameScope _scope54;

		internal NameScope _scope55;

		internal NameScope _scope56;

		internal NameScope _scope57;

		internal NameScope _scope58;

		internal NameScope _scope59;

		internal NameScope _scope60;

		internal NameScope _scope61;

		internal NameScope _scope62;

		internal NameScope _scope63;

		internal NameScope _scope64;

		internal NameScope _scope65;

		internal NameScope _scope66;

		internal NameScope _scope67;

		internal NameScope _scope68;

		internal NameScope _scope69;

		internal NameScope _scope70;

		internal NameScope _scope71;

		internal NameScope _scope72;

		internal NameScope _scope73;

		internal NameScope _scope74;

		internal NameScope _scope75;

		internal NameScope _scope76;

		internal NameScope _scope77;

		internal NameScope _scope78;

		internal NameScope _scope79;

		internal NameScope _scope80;

		internal NameScope _scope81;

		internal NameScope _scope82;

		internal NameScope _scope83;

		internal NameScope _scope84;

		internal NameScope _scope85;

		internal NameScope _scope86;

		internal NameScope _scope87;

		internal NameScope _scope88;

		internal NameScope _scope89;

		internal NameScope _scope90;

		internal NameScope _scope91;

		internal NameScope _scope92;

		internal NameScope _scope93;

		internal NameScope _scope94;

		internal NameScope _scope95;

		internal object LoadDataTemplate()
		{
			NameScope nameScope = _scope0;
			NameScope nameScope2 = _scope1;
			NameScope nameScope3 = _scope2;
			NameScope nameScope4 = _scope3;
			NameScope nameScope5 = _scope4;
			NameScope nameScope6 = _scope5;
			NameScope nameScope7 = _scope6;
			NameScope nameScope8 = _scope7;
			NameScope nameScope9 = _scope8;
			NameScope nameScope10 = _scope9;
			NameScope nameScope11 = _scope10;
			NameScope nameScope12 = _scope11;
			NameScope nameScope13 = _scope12;
			NameScope nameScope14 = _scope13;
			NameScope nameScope15 = _scope14;
			NameScope nameScope16 = _scope15;
			NameScope nameScope17 = _scope16;
			NameScope nameScope18 = _scope17;
			NameScope nameScope19 = _scope18;
			NameScope nameScope20 = _scope19;
			NameScope nameScope21 = _scope20;
			NameScope nameScope22 = _scope21;
			NameScope nameScope23 = _scope22;
			NameScope nameScope24 = _scope23;
			NameScope nameScope25 = _scope24;
			NameScope nameScope26 = _scope25;
			NameScope nameScope27 = _scope26;
			NameScope nameScope28 = _scope27;
			NameScope nameScope29 = _scope28;
			NameScope nameScope30 = _scope29;
			NameScope nameScope31 = _scope30;
			NameScope nameScope32 = _scope31;
			NameScope nameScope33 = _scope32;
			NameScope nameScope34 = _scope33;
			NameScope nameScope35 = _scope34;
			NameScope nameScope36 = _scope35;
			NameScope nameScope37 = _scope36;
			NameScope nameScope38 = _scope37;
			NameScope nameScope39 = _scope38;
			NameScope nameScope40 = _scope39;
			NameScope nameScope41 = _scope40;
			NameScope nameScope42 = _scope41;
			NameScope nameScope43 = _scope42;
			NameScope nameScope44 = _scope43;
			NameScope nameScope45 = _scope44;
			NameScope nameScope46 = _scope45;
			NameScope nameScope47 = _scope46;
			NameScope nameScope48 = _scope47;
			NameScope nameScope49 = _scope48;
			NameScope nameScope50 = _scope49;
			NameScope nameScope51 = _scope50;
			NameScope nameScope52 = _scope51;
			NameScope nameScope53 = _scope52;
			NameScope nameScope54 = _scope53;
			NameScope nameScope55 = _scope54;
			NameScope nameScope56 = _scope55;
			NameScope nameScope57 = _scope56;
			NameScope nameScope58 = _scope57;
			NameScope nameScope59 = _scope58;
			NameScope nameScope60 = _scope59;
			NameScope nameScope61 = _scope60;
			NameScope nameScope62 = _scope61;
			NameScope nameScope63 = _scope62;
			NameScope nameScope64 = _scope63;
			NameScope nameScope65 = _scope64;
			NameScope nameScope66 = _scope65;
			NameScope nameScope67 = _scope66;
			NameScope nameScope68 = _scope67;
			NameScope nameScope69 = _scope68;
			NameScope nameScope70 = _scope69;
			NameScope nameScope71 = _scope70;
			NameScope nameScope72 = _scope71;
			NameScope nameScope73 = _scope72;
			NameScope nameScope74 = _scope73;
			NameScope nameScope75 = _scope74;
			NameScope nameScope76 = _scope75;
			NameScope nameScope77 = _scope76;
			NameScope nameScope78 = _scope77;
			NameScope nameScope79 = _scope78;
			NameScope nameScope80 = _scope79;
			NameScope nameScope81 = _scope80;
			NameScope nameScope82 = _scope81;
			NameScope nameScope83 = _scope82;
			NameScope nameScope84 = _scope83;
			NameScope nameScope85 = _scope84;
			NameScope nameScope86 = _scope85;
			NameScope nameScope87 = _scope86;
			NameScope nameScope88 = _scope87;
			NameScope nameScope89 = _scope88;
			NameScope nameScope90 = _scope89;
			NameScope nameScope91 = _scope90;
			NameScope nameScope92 = _scope91;
			NameScope nameScope93 = _scope92;
			NameScope nameScope94 = _scope93;
			NameScope nameScope95 = _scope94;
			NameScope nameScope96 = _scope95;
			BindingExtension bindingExtension = new BindingExtension();
			BindingExtension bindingExtension2 = new BindingExtension();
			DynamicResourceExtension dynamicResourceExtension = new DynamicResourceExtension();
			DynamicResourceExtension dynamicResourceExtension2 = new DynamicResourceExtension();
			DynamicResourceExtension dynamicResourceExtension3 = new DynamicResourceExtension();
			DynamicResourceExtension dynamicResourceExtension4 = new DynamicResourceExtension();
			ReferenceExtension referenceExtension = new ReferenceExtension();
			BindingExtension bindingExtension3 = new BindingExtension();
			BindingExtension bindingExtension4 = new BindingExtension();
			Badge badge = new Badge();
			NameScope nameScope97 = new NameScope();
			NameScope.SetNameScope(badge, nameScope97);
			bindingExtension.Path = "Description";
			XamlServiceProvider xamlServiceProvider = new XamlServiceProvider();
			Type? typeFromHandle = typeof(IXamlTypeResolver);
			XmlNamespaceResolver xmlNamespaceResolver = new XmlNamespaceResolver();
			xmlNamespaceResolver.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
			xmlNamespaceResolver.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
			xmlNamespaceResolver.Add("vm", "clr-namespace:Colibri.App.ViewModels.Home");
			xmlNamespaceResolver.Add("local", "clr-namespace:Colibri.App.Features");
			xmlNamespaceResolver.Add("icons", "clr-namespace:Colibri.App.Models");
			xmlNamespaceResolver.Add("lblControls", "clr-namespace:Colibri.App.Controls.Label");
			xmlNamespaceResolver.Add("controls", "clr-namespace:Colibri.App.Controls");
			xmlNamespaceResolver.Add("toolkit", "http://schemas.microsoft.com/dotnet/2022/maui/toolkit");
			xamlServiceProvider.Add(typeFromHandle, new XamlTypeResolver(xmlNamespaceResolver, typeof(_003CInitializeComponent_003E_anonXamlCDataTemplate_4).Assembly));
			BindingBase binding = ((IMarkupExtension<BindingBase>)bindingExtension).ProvideValue((IServiceProvider)xamlServiceProvider);
			badge.SetBinding(Badge.TextProperty, binding);
			badge.SetValue(Badge.IsSelectableProperty, true);
			bindingExtension2.Path = "IsSelected";
			XamlServiceProvider xamlServiceProvider2 = new XamlServiceProvider();
			Type? typeFromHandle2 = typeof(IXamlTypeResolver);
			XmlNamespaceResolver xmlNamespaceResolver2 = new XmlNamespaceResolver();
			xmlNamespaceResolver2.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
			xmlNamespaceResolver2.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
			xmlNamespaceResolver2.Add("vm", "clr-namespace:Colibri.App.ViewModels.Home");
			xmlNamespaceResolver2.Add("local", "clr-namespace:Colibri.App.Features");
			xmlNamespaceResolver2.Add("icons", "clr-namespace:Colibri.App.Models");
			xmlNamespaceResolver2.Add("lblControls", "clr-namespace:Colibri.App.Controls.Label");
			xmlNamespaceResolver2.Add("controls", "clr-namespace:Colibri.App.Controls");
			xmlNamespaceResolver2.Add("toolkit", "http://schemas.microsoft.com/dotnet/2022/maui/toolkit");
			xamlServiceProvider2.Add(typeFromHandle2, new XamlTypeResolver(xmlNamespaceResolver2, typeof(_003CInitializeComponent_003E_anonXamlCDataTemplate_4).Assembly));
			BindingBase binding2 = ((IMarkupExtension<BindingBase>)bindingExtension2).ProvideValue((IServiceProvider)xamlServiceProvider2);
			badge.SetBinding(Badge.IsSelectedProperty, binding2);
			badge.SetValue(Badge.AutoHeightSizeProperty, false);
			badge.SetValue(Badge.HeightSizeProperty, 36.0);
			badge.SetValue(Badge.SizeProperty, 88.0);
			badge.SetValue(Badge.BorderPaddingProperty, new Thickness(14.0, 6.0));
			dynamicResourceExtension.Key = "Primary10";
			XamlServiceProvider xamlServiceProvider3 = new XamlServiceProvider();
			xamlServiceProvider3.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(80, 29)));
			DynamicResource dynamicResource = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension).ProvideValue((IServiceProvider)xamlServiceProvider3);
			((IDynamicResourceHandler)badge).SetDynamicResource(Badge.BackgroundColorProperty, dynamicResource.Key);
			dynamicResourceExtension2.Key = "Default60";
			XamlServiceProvider xamlServiceProvider4 = new XamlServiceProvider();
			xamlServiceProvider4.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(81, 29)));
			DynamicResource dynamicResource2 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension2).ProvideValue((IServiceProvider)xamlServiceProvider4);
			((IDynamicResourceHandler)badge).SetDynamicResource(Badge.TextColorProperty, dynamicResource2.Key);
			dynamicResourceExtension3.Key = "Primary50";
			XamlServiceProvider xamlServiceProvider5 = new XamlServiceProvider();
			xamlServiceProvider5.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(82, 29)));
			DynamicResource dynamicResource3 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension3).ProvideValue((IServiceProvider)xamlServiceProvider5);
			((IDynamicResourceHandler)badge).SetDynamicResource(Badge.SelectedBackgroundColorProperty, dynamicResource3.Key);
			dynamicResourceExtension4.Key = "Default10";
			XamlServiceProvider xamlServiceProvider6 = new XamlServiceProvider();
			xamlServiceProvider6.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(83, 29)));
			DynamicResource dynamicResource4 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension4).ProvideValue((IServiceProvider)xamlServiceProvider6);
			((IDynamicResourceHandler)badge).SetDynamicResource(Badge.SelectedTextColorProperty, dynamicResource4.Key);
			referenceExtension.Name = "Root";
			XamlServiceProvider xamlServiceProvider7 = new XamlServiceProvider();
			Type? typeFromHandle3 = typeof(IProvideValueTarget);
			int num;
			object[] array = new object[(num = parentValues.Length) + 2];
			Array.Copy(parentValues, 0, array, 2, num);
			array[0] = bindingExtension3;
			array[1] = badge;
			object service;
			xamlServiceProvider7.Add(typeFromHandle3, service = new SimpleValueTargetProvider(array, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[8] { nameScope97, nameScope97, nameScope97, nameScope60, nameScope50, nameScope44, nameScope7, nameScope }, root));
			xamlServiceProvider7.Add(typeof(IReferenceProvider), service);
			xamlServiceProvider7.Add(typeof(IRootObjectProvider), service);
			object source = ((IMarkupExtension)referenceExtension).ProvideValue((IServiceProvider)xamlServiceProvider7);
			bindingExtension3.Source = source;
			bindingExtension3.Path = "BindingContext.SelectCategoryCommand";
			XamlServiceProvider xamlServiceProvider8 = new XamlServiceProvider();
			Type? typeFromHandle4 = typeof(IXamlTypeResolver);
			XmlNamespaceResolver xmlNamespaceResolver3 = new XmlNamespaceResolver();
			xmlNamespaceResolver3.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
			xmlNamespaceResolver3.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
			xmlNamespaceResolver3.Add("vm", "clr-namespace:Colibri.App.ViewModels.Home");
			xmlNamespaceResolver3.Add("local", "clr-namespace:Colibri.App.Features");
			xmlNamespaceResolver3.Add("icons", "clr-namespace:Colibri.App.Models");
			xmlNamespaceResolver3.Add("lblControls", "clr-namespace:Colibri.App.Controls.Label");
			xmlNamespaceResolver3.Add("controls", "clr-namespace:Colibri.App.Controls");
			xmlNamespaceResolver3.Add("toolkit", "http://schemas.microsoft.com/dotnet/2022/maui/toolkit");
			xamlServiceProvider8.Add(typeFromHandle4, new XamlTypeResolver(xmlNamespaceResolver3, typeof(_003CInitializeComponent_003E_anonXamlCDataTemplate_4).Assembly));
			BindingBase binding3 = ((IMarkupExtension<BindingBase>)bindingExtension3).ProvideValue((IServiceProvider)xamlServiceProvider8);
			badge.SetBinding(Badge.CommandProperty, binding3);
			bindingExtension4.Path = ".";
			XamlServiceProvider xamlServiceProvider9 = new XamlServiceProvider();
			Type? typeFromHandle5 = typeof(IXamlTypeResolver);
			XmlNamespaceResolver xmlNamespaceResolver4 = new XmlNamespaceResolver();
			xmlNamespaceResolver4.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
			xmlNamespaceResolver4.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
			xmlNamespaceResolver4.Add("vm", "clr-namespace:Colibri.App.ViewModels.Home");
			xmlNamespaceResolver4.Add("local", "clr-namespace:Colibri.App.Features");
			xmlNamespaceResolver4.Add("icons", "clr-namespace:Colibri.App.Models");
			xmlNamespaceResolver4.Add("lblControls", "clr-namespace:Colibri.App.Controls.Label");
			xmlNamespaceResolver4.Add("controls", "clr-namespace:Colibri.App.Controls");
			xmlNamespaceResolver4.Add("toolkit", "http://schemas.microsoft.com/dotnet/2022/maui/toolkit");
			xamlServiceProvider9.Add(typeFromHandle5, new XamlTypeResolver(xmlNamespaceResolver4, typeof(_003CInitializeComponent_003E_anonXamlCDataTemplate_4).Assembly));
			BindingBase binding4 = ((IMarkupExtension<BindingBase>)bindingExtension4).ProvideValue((IServiceProvider)xamlServiceProvider9);
			badge.SetBinding(Badge.CommandParameterProperty, binding4);
			return badge;
		}
	}

	[CompilerGenerated]
	private sealed class _003CInitializeComponent_003E_anonXamlCDataTemplate_5
	{
		internal object[] parentValues;

		internal MovementsPage root;

		internal NameScope _scope0;

		internal NameScope _scope1;

		internal NameScope _scope2;

		internal NameScope _scope3;

		internal NameScope _scope4;

		internal NameScope _scope5;

		internal NameScope _scope6;

		internal NameScope _scope7;

		internal NameScope _scope8;

		internal NameScope _scope9;

		internal NameScope _scope10;

		internal NameScope _scope11;

		internal NameScope _scope12;

		internal NameScope _scope13;

		internal NameScope _scope14;

		internal NameScope _scope15;

		internal NameScope _scope16;

		internal NameScope _scope17;

		internal NameScope _scope18;

		internal NameScope _scope19;

		internal NameScope _scope20;

		internal NameScope _scope21;

		internal NameScope _scope22;

		internal NameScope _scope23;

		internal NameScope _scope24;

		internal NameScope _scope25;

		internal NameScope _scope26;

		internal NameScope _scope27;

		internal NameScope _scope28;

		internal NameScope _scope29;

		internal NameScope _scope30;

		internal NameScope _scope31;

		internal NameScope _scope32;

		internal NameScope _scope33;

		internal NameScope _scope34;

		internal NameScope _scope35;

		internal NameScope _scope36;

		internal NameScope _scope37;

		internal NameScope _scope38;

		internal NameScope _scope39;

		internal NameScope _scope40;

		internal NameScope _scope41;

		internal NameScope _scope42;

		internal NameScope _scope43;

		internal NameScope _scope44;

		internal NameScope _scope45;

		internal NameScope _scope46;

		internal NameScope _scope47;

		internal NameScope _scope48;

		internal NameScope _scope49;

		internal NameScope _scope50;

		internal NameScope _scope51;

		internal NameScope _scope52;

		internal NameScope _scope53;

		internal NameScope _scope54;

		internal NameScope _scope55;

		internal NameScope _scope56;

		internal NameScope _scope57;

		internal NameScope _scope58;

		internal NameScope _scope59;

		internal NameScope _scope60;

		internal NameScope _scope61;

		internal NameScope _scope62;

		internal NameScope _scope63;

		internal NameScope _scope64;

		internal NameScope _scope65;

		internal NameScope _scope66;

		internal NameScope _scope67;

		internal NameScope _scope68;

		internal NameScope _scope69;

		internal NameScope _scope70;

		internal NameScope _scope71;

		internal NameScope _scope72;

		internal NameScope _scope73;

		internal NameScope _scope74;

		internal NameScope _scope75;

		internal NameScope _scope76;

		internal NameScope _scope77;

		internal NameScope _scope78;

		internal NameScope _scope79;

		internal NameScope _scope80;

		internal NameScope _scope81;

		internal NameScope _scope82;

		internal NameScope _scope83;

		internal NameScope _scope84;

		internal NameScope _scope85;

		internal NameScope _scope86;

		internal NameScope _scope87;

		internal NameScope _scope88;

		internal NameScope _scope89;

		internal NameScope _scope90;

		internal NameScope _scope91;

		internal NameScope _scope92;

		internal NameScope _scope93;

		internal NameScope _scope94;

		internal NameScope _scope95;

		internal object LoadDataTemplate()
		{
			NameScope nameScope = _scope0;
			NameScope nameScope2 = _scope1;
			NameScope nameScope3 = _scope2;
			NameScope nameScope4 = _scope3;
			NameScope nameScope5 = _scope4;
			NameScope nameScope6 = _scope5;
			NameScope nameScope7 = _scope6;
			NameScope nameScope8 = _scope7;
			NameScope nameScope9 = _scope8;
			NameScope nameScope10 = _scope9;
			NameScope nameScope11 = _scope10;
			NameScope nameScope12 = _scope11;
			NameScope nameScope13 = _scope12;
			NameScope nameScope14 = _scope13;
			NameScope nameScope15 = _scope14;
			NameScope nameScope16 = _scope15;
			NameScope nameScope17 = _scope16;
			NameScope nameScope18 = _scope17;
			NameScope nameScope19 = _scope18;
			NameScope nameScope20 = _scope19;
			NameScope nameScope21 = _scope20;
			NameScope nameScope22 = _scope21;
			NameScope nameScope23 = _scope22;
			NameScope nameScope24 = _scope23;
			NameScope nameScope25 = _scope24;
			NameScope nameScope26 = _scope25;
			NameScope nameScope27 = _scope26;
			NameScope nameScope28 = _scope27;
			NameScope nameScope29 = _scope28;
			NameScope nameScope30 = _scope29;
			NameScope nameScope31 = _scope30;
			NameScope nameScope32 = _scope31;
			NameScope nameScope33 = _scope32;
			NameScope nameScope34 = _scope33;
			NameScope nameScope35 = _scope34;
			NameScope nameScope36 = _scope35;
			NameScope nameScope37 = _scope36;
			NameScope nameScope38 = _scope37;
			NameScope nameScope39 = _scope38;
			NameScope nameScope40 = _scope39;
			NameScope nameScope41 = _scope40;
			NameScope nameScope42 = _scope41;
			NameScope nameScope43 = _scope42;
			NameScope nameScope44 = _scope43;
			NameScope nameScope45 = _scope44;
			NameScope nameScope46 = _scope45;
			NameScope nameScope47 = _scope46;
			NameScope nameScope48 = _scope47;
			NameScope nameScope49 = _scope48;
			NameScope nameScope50 = _scope49;
			NameScope nameScope51 = _scope50;
			NameScope nameScope52 = _scope51;
			NameScope nameScope53 = _scope52;
			NameScope nameScope54 = _scope53;
			NameScope nameScope55 = _scope54;
			NameScope nameScope56 = _scope55;
			NameScope nameScope57 = _scope56;
			NameScope nameScope58 = _scope57;
			NameScope nameScope59 = _scope58;
			NameScope nameScope60 = _scope59;
			NameScope nameScope61 = _scope60;
			NameScope nameScope62 = _scope61;
			NameScope nameScope63 = _scope62;
			NameScope nameScope64 = _scope63;
			NameScope nameScope65 = _scope64;
			NameScope nameScope66 = _scope65;
			NameScope nameScope67 = _scope66;
			NameScope nameScope68 = _scope67;
			NameScope nameScope69 = _scope68;
			NameScope nameScope70 = _scope69;
			NameScope nameScope71 = _scope70;
			NameScope nameScope72 = _scope71;
			NameScope nameScope73 = _scope72;
			NameScope nameScope74 = _scope73;
			NameScope nameScope75 = _scope74;
			NameScope nameScope76 = _scope75;
			NameScope nameScope77 = _scope76;
			NameScope nameScope78 = _scope77;
			NameScope nameScope79 = _scope78;
			NameScope nameScope80 = _scope79;
			NameScope nameScope81 = _scope80;
			NameScope nameScope82 = _scope81;
			NameScope nameScope83 = _scope82;
			NameScope nameScope84 = _scope83;
			NameScope nameScope85 = _scope84;
			NameScope nameScope86 = _scope85;
			NameScope nameScope87 = _scope86;
			NameScope nameScope88 = _scope87;
			NameScope nameScope89 = _scope88;
			NameScope nameScope90 = _scope89;
			NameScope nameScope91 = _scope90;
			NameScope nameScope92 = _scope91;
			NameScope nameScope93 = _scope92;
			NameScope nameScope94 = _scope93;
			NameScope nameScope95 = _scope94;
			NameScope nameScope96 = _scope95;
			DynamicResourceExtension dynamicResourceExtension = new DynamicResourceExtension();
			BindingExtension bindingExtension = new BindingExtension();
			DynamicResourceExtension dynamicResourceExtension2 = new DynamicResourceExtension();
			Label label = new Label();
			StackLayout stackLayout = new StackLayout();
			ViewCell viewCell = new ViewCell();
			NameScope nameScope97 = new NameScope();
			NameScope.SetNameScope(viewCell, nameScope97);
			stackLayout.transientNamescope = nameScope97;
			label.transientNamescope = nameScope97;
			viewCell.Height = 20.0;
			dynamicResourceExtension.Key = "BgFrameContent";
			XamlServiceProvider xamlServiceProvider = new XamlServiceProvider();
			xamlServiceProvider.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(111, 37)));
			DynamicResource dynamicResource = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension).ProvideValue((IServiceProvider)xamlServiceProvider);
			((IDynamicResourceHandler)stackLayout).SetDynamicResource(VisualElement.BackgroundProperty, dynamicResource.Key);
			bindingExtension.Path = "Date";
			XamlServiceProvider xamlServiceProvider2 = new XamlServiceProvider();
			Type? typeFromHandle = typeof(IXamlTypeResolver);
			XmlNamespaceResolver xmlNamespaceResolver = new XmlNamespaceResolver();
			xmlNamespaceResolver.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
			xmlNamespaceResolver.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
			xmlNamespaceResolver.Add("vm", "clr-namespace:Colibri.App.ViewModels.Home");
			xmlNamespaceResolver.Add("local", "clr-namespace:Colibri.App.Features");
			xmlNamespaceResolver.Add("icons", "clr-namespace:Colibri.App.Models");
			xmlNamespaceResolver.Add("lblControls", "clr-namespace:Colibri.App.Controls.Label");
			xmlNamespaceResolver.Add("controls", "clr-namespace:Colibri.App.Controls");
			xmlNamespaceResolver.Add("toolkit", "http://schemas.microsoft.com/dotnet/2022/maui/toolkit");
			xamlServiceProvider2.Add(typeFromHandle, new XamlTypeResolver(xmlNamespaceResolver, typeof(_003CInitializeComponent_003E_anonXamlCDataTemplate_5).Assembly));
			BindingBase binding = ((IMarkupExtension<BindingBase>)bindingExtension).ProvideValue((IServiceProvider)xamlServiceProvider2);
			label.SetBinding(Label.TextProperty, binding);
			dynamicResourceExtension2.Key = "Default80";
			XamlServiceProvider xamlServiceProvider3 = new XamlServiceProvider();
			xamlServiceProvider3.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(114, 41)));
			DynamicResource dynamicResource2 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension2).ProvideValue((IServiceProvider)xamlServiceProvider3);
			((IDynamicResourceHandler)label).SetDynamicResource(Label.TextColorProperty, dynamicResource2.Key);
			label.SetValue(Label.FontSizeProperty, 14.0);
			label.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
			label.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Start);
			label.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
			stackLayout.Children.Add(label);
			viewCell.View = stackLayout;
			return viewCell;
		}
	}

	[CompilerGenerated]
	private sealed class _003CInitializeComponent_003E_anonXamlCDataTemplate_6
	{
		internal object[] parentValues;

		internal MovementsPage root;

		internal NameScope _scope0;

		internal NameScope _scope1;

		internal NameScope _scope2;

		internal NameScope _scope3;

		internal NameScope _scope4;

		internal NameScope _scope5;

		internal NameScope _scope6;

		internal NameScope _scope7;

		internal NameScope _scope8;

		internal NameScope _scope9;

		internal NameScope _scope10;

		internal NameScope _scope11;

		internal NameScope _scope12;

		internal NameScope _scope13;

		internal NameScope _scope14;

		internal NameScope _scope15;

		internal NameScope _scope16;

		internal NameScope _scope17;

		internal NameScope _scope18;

		internal NameScope _scope19;

		internal NameScope _scope20;

		internal NameScope _scope21;

		internal NameScope _scope22;

		internal NameScope _scope23;

		internal NameScope _scope24;

		internal NameScope _scope25;

		internal NameScope _scope26;

		internal NameScope _scope27;

		internal NameScope _scope28;

		internal NameScope _scope29;

		internal NameScope _scope30;

		internal NameScope _scope31;

		internal NameScope _scope32;

		internal NameScope _scope33;

		internal NameScope _scope34;

		internal NameScope _scope35;

		internal NameScope _scope36;

		internal NameScope _scope37;

		internal NameScope _scope38;

		internal NameScope _scope39;

		internal NameScope _scope40;

		internal NameScope _scope41;

		internal NameScope _scope42;

		internal NameScope _scope43;

		internal NameScope _scope44;

		internal NameScope _scope45;

		internal NameScope _scope46;

		internal NameScope _scope47;

		internal NameScope _scope48;

		internal NameScope _scope49;

		internal NameScope _scope50;

		internal NameScope _scope51;

		internal NameScope _scope52;

		internal NameScope _scope53;

		internal NameScope _scope54;

		internal NameScope _scope55;

		internal NameScope _scope56;

		internal NameScope _scope57;

		internal NameScope _scope58;

		internal NameScope _scope59;

		internal NameScope _scope60;

		internal NameScope _scope61;

		internal NameScope _scope62;

		internal NameScope _scope63;

		internal NameScope _scope64;

		internal NameScope _scope65;

		internal NameScope _scope66;

		internal NameScope _scope67;

		internal NameScope _scope68;

		internal NameScope _scope69;

		internal NameScope _scope70;

		internal NameScope _scope71;

		internal NameScope _scope72;

		internal NameScope _scope73;

		internal NameScope _scope74;

		internal NameScope _scope75;

		internal NameScope _scope76;

		internal NameScope _scope77;

		internal NameScope _scope78;

		internal NameScope _scope79;

		internal NameScope _scope80;

		internal NameScope _scope81;

		internal NameScope _scope82;

		internal NameScope _scope83;

		internal NameScope _scope84;

		internal NameScope _scope85;

		internal NameScope _scope86;

		internal NameScope _scope87;

		internal NameScope _scope88;

		internal NameScope _scope89;

		internal NameScope _scope90;

		internal NameScope _scope91;

		internal NameScope _scope92;

		internal NameScope _scope93;

		internal NameScope _scope94;

		internal NameScope _scope95;

		internal object LoadDataTemplate()
		{
			NameScope nameScope = _scope0;
			NameScope nameScope2 = _scope1;
			NameScope nameScope3 = _scope2;
			NameScope nameScope4 = _scope3;
			NameScope nameScope5 = _scope4;
			NameScope nameScope6 = _scope5;
			NameScope nameScope7 = _scope6;
			NameScope nameScope8 = _scope7;
			NameScope nameScope9 = _scope8;
			NameScope nameScope10 = _scope9;
			NameScope nameScope11 = _scope10;
			NameScope nameScope12 = _scope11;
			NameScope nameScope13 = _scope12;
			NameScope nameScope14 = _scope13;
			NameScope nameScope15 = _scope14;
			NameScope nameScope16 = _scope15;
			NameScope nameScope17 = _scope16;
			NameScope nameScope18 = _scope17;
			NameScope nameScope19 = _scope18;
			NameScope nameScope20 = _scope19;
			NameScope nameScope21 = _scope20;
			NameScope nameScope22 = _scope21;
			NameScope nameScope23 = _scope22;
			NameScope nameScope24 = _scope23;
			NameScope nameScope25 = _scope24;
			NameScope nameScope26 = _scope25;
			NameScope nameScope27 = _scope26;
			NameScope nameScope28 = _scope27;
			NameScope nameScope29 = _scope28;
			NameScope nameScope30 = _scope29;
			NameScope nameScope31 = _scope30;
			NameScope nameScope32 = _scope31;
			NameScope nameScope33 = _scope32;
			NameScope nameScope34 = _scope33;
			NameScope nameScope35 = _scope34;
			NameScope nameScope36 = _scope35;
			NameScope nameScope37 = _scope36;
			NameScope nameScope38 = _scope37;
			NameScope nameScope39 = _scope38;
			NameScope nameScope40 = _scope39;
			NameScope nameScope41 = _scope40;
			NameScope nameScope42 = _scope41;
			NameScope nameScope43 = _scope42;
			NameScope nameScope44 = _scope43;
			NameScope nameScope45 = _scope44;
			NameScope nameScope46 = _scope45;
			NameScope nameScope47 = _scope46;
			NameScope nameScope48 = _scope47;
			NameScope nameScope49 = _scope48;
			NameScope nameScope50 = _scope49;
			NameScope nameScope51 = _scope50;
			NameScope nameScope52 = _scope51;
			NameScope nameScope53 = _scope52;
			NameScope nameScope54 = _scope53;
			NameScope nameScope55 = _scope54;
			NameScope nameScope56 = _scope55;
			NameScope nameScope57 = _scope56;
			NameScope nameScope58 = _scope57;
			NameScope nameScope59 = _scope58;
			NameScope nameScope60 = _scope59;
			NameScope nameScope61 = _scope60;
			NameScope nameScope62 = _scope61;
			NameScope nameScope63 = _scope62;
			NameScope nameScope64 = _scope63;
			NameScope nameScope65 = _scope64;
			NameScope nameScope66 = _scope65;
			NameScope nameScope67 = _scope66;
			NameScope nameScope68 = _scope67;
			NameScope nameScope69 = _scope68;
			NameScope nameScope70 = _scope69;
			NameScope nameScope71 = _scope70;
			NameScope nameScope72 = _scope71;
			NameScope nameScope73 = _scope72;
			NameScope nameScope74 = _scope73;
			NameScope nameScope75 = _scope74;
			NameScope nameScope76 = _scope75;
			NameScope nameScope77 = _scope76;
			NameScope nameScope78 = _scope77;
			NameScope nameScope79 = _scope78;
			NameScope nameScope80 = _scope79;
			NameScope nameScope81 = _scope80;
			NameScope nameScope82 = _scope81;
			NameScope nameScope83 = _scope82;
			NameScope nameScope84 = _scope83;
			NameScope nameScope85 = _scope84;
			NameScope nameScope86 = _scope85;
			NameScope nameScope87 = _scope86;
			NameScope nameScope88 = _scope87;
			NameScope nameScope89 = _scope88;
			NameScope nameScope90 = _scope89;
			NameScope nameScope91 = _scope90;
			NameScope nameScope92 = _scope91;
			NameScope nameScope93 = _scope92;
			NameScope nameScope94 = _scope93;
			NameScope nameScope95 = _scope94;
			NameScope nameScope96 = _scope95;
			DynamicResourceExtension dynamicResourceExtension = new DynamicResourceExtension();
			RowDefinition rowDefinition = new RowDefinition();
			RowDefinition rowDefinition2 = new RowDefinition();
			RowDefinition rowDefinition3 = new RowDefinition();
			ColumnDefinition columnDefinition = new ColumnDefinition();
			ColumnDefinition columnDefinition2 = new ColumnDefinition();
			BindingExtension bindingExtension = new BindingExtension();
			BindingExtension bindingExtension2 = new BindingExtension();
			TapGestureRecognizer tapGestureRecognizer = new TapGestureRecognizer();
			BindingExtension bindingExtension3 = new BindingExtension();
			DynamicResourceExtension dynamicResourceExtension2 = new DynamicResourceExtension();
			BindingExtension bindingExtension4 = new BindingExtension();
			Setter setter = new Setter();
			DataTrigger dataTrigger = new DataTrigger(typeof(Label));
			Label label = new Label();
			BindingExtension bindingExtension5 = new BindingExtension();
			DynamicResourceExtension dynamicResourceExtension3 = new DynamicResourceExtension();
			BindingExtension bindingExtension6 = new BindingExtension();
			Setter setter2 = new Setter();
			DataTrigger dataTrigger2 = new DataTrigger(typeof(Label));
			Label label2 = new Label();
			BindingExtension bindingExtension7 = new BindingExtension();
			BindingExtension bindingExtension8 = new BindingExtension();
			BindingExtension bindingExtension9 = new BindingExtension();
			BindingExtension bindingExtension10 = new BindingExtension();
			BindingExtension bindingExtension11 = new BindingExtension();
			BalanceLabel balanceLabel = new BalanceLabel();
			DynamicResourceExtension dynamicResourceExtension4 = new DynamicResourceExtension();
			BoxView boxView = new BoxView();
			Grid grid = new Grid();
			ViewCell viewCell = new ViewCell();
			NameScope nameScope97 = new NameScope();
			NameScope.SetNameScope(viewCell, nameScope97);
			grid.transientNamescope = nameScope97;
			tapGestureRecognizer.transientNamescope = nameScope97;
			label.transientNamescope = nameScope97;
			label2.transientNamescope = nameScope97;
			balanceLabel.transientNamescope = nameScope97;
			boxView.transientNamescope = nameScope97;
			grid.SetValue(Microsoft.Maui.Controls.Layout.PaddingProperty, new Thickness(10.0, 10.0, 0.0, 0.0));
			dynamicResourceExtension.Key = "BgFrameContent";
			XamlServiceProvider xamlServiceProvider = new XamlServiceProvider();
			xamlServiceProvider.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(129, 37)));
			DynamicResource dynamicResource = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension).ProvideValue((IServiceProvider)xamlServiceProvider);
			((IDynamicResourceHandler)grid).SetDynamicResource(VisualElement.BackgroundProperty, dynamicResource.Key);
			rowDefinition.SetValue(RowDefinition.HeightProperty, GridLength.Auto);
			((DefinitionCollection<RowDefinition>)grid.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition);
			rowDefinition2.SetValue(RowDefinition.HeightProperty, GridLength.Auto);
			((DefinitionCollection<RowDefinition>)grid.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition2);
			rowDefinition3.SetValue(RowDefinition.HeightProperty, GridLength.Auto);
			((DefinitionCollection<RowDefinition>)grid.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition3);
			columnDefinition.SetValue(ColumnDefinition.WidthProperty, GridLength.Star);
			((DefinitionCollection<ColumnDefinition>)grid.GetValue(Grid.ColumnDefinitionsProperty)).Add(columnDefinition);
			columnDefinition2.SetValue(ColumnDefinition.WidthProperty, GridLength.Auto);
			((DefinitionCollection<ColumnDefinition>)grid.GetValue(Grid.ColumnDefinitionsProperty)).Add(columnDefinition2);
			bindingExtension.Path = "SelectedMovementCommand";
			XamlServiceProvider xamlServiceProvider2 = new XamlServiceProvider();
			Type? typeFromHandle = typeof(IXamlTypeResolver);
			XmlNamespaceResolver xmlNamespaceResolver = new XmlNamespaceResolver();
			xmlNamespaceResolver.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
			xmlNamespaceResolver.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
			xmlNamespaceResolver.Add("vm", "clr-namespace:Colibri.App.ViewModels.Home");
			xmlNamespaceResolver.Add("local", "clr-namespace:Colibri.App.Features");
			xmlNamespaceResolver.Add("icons", "clr-namespace:Colibri.App.Models");
			xmlNamespaceResolver.Add("lblControls", "clr-namespace:Colibri.App.Controls.Label");
			xmlNamespaceResolver.Add("controls", "clr-namespace:Colibri.App.Controls");
			xmlNamespaceResolver.Add("toolkit", "http://schemas.microsoft.com/dotnet/2022/maui/toolkit");
			xamlServiceProvider2.Add(typeFromHandle, new XamlTypeResolver(xmlNamespaceResolver, typeof(_003CInitializeComponent_003E_anonXamlCDataTemplate_6).Assembly));
			BindingBase binding = ((IMarkupExtension<BindingBase>)bindingExtension).ProvideValue((IServiceProvider)xamlServiceProvider2);
			tapGestureRecognizer.SetBinding(TapGestureRecognizer.CommandProperty, binding);
			bindingExtension2.Path = ".";
			XamlServiceProvider xamlServiceProvider3 = new XamlServiceProvider();
			Type? typeFromHandle2 = typeof(IXamlTypeResolver);
			XmlNamespaceResolver xmlNamespaceResolver2 = new XmlNamespaceResolver();
			xmlNamespaceResolver2.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
			xmlNamespaceResolver2.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
			xmlNamespaceResolver2.Add("vm", "clr-namespace:Colibri.App.ViewModels.Home");
			xmlNamespaceResolver2.Add("local", "clr-namespace:Colibri.App.Features");
			xmlNamespaceResolver2.Add("icons", "clr-namespace:Colibri.App.Models");
			xmlNamespaceResolver2.Add("lblControls", "clr-namespace:Colibri.App.Controls.Label");
			xmlNamespaceResolver2.Add("controls", "clr-namespace:Colibri.App.Controls");
			xmlNamespaceResolver2.Add("toolkit", "http://schemas.microsoft.com/dotnet/2022/maui/toolkit");
			xamlServiceProvider3.Add(typeFromHandle2, new XamlTypeResolver(xmlNamespaceResolver2, typeof(_003CInitializeComponent_003E_anonXamlCDataTemplate_6).Assembly));
			BindingBase binding2 = ((IMarkupExtension<BindingBase>)bindingExtension2).ProvideValue((IServiceProvider)xamlServiceProvider3);
			tapGestureRecognizer.SetBinding(TapGestureRecognizer.CommandParameterProperty, binding2);
			grid.GestureRecognizers.Add(tapGestureRecognizer);
			label.SetValue(Grid.RowProperty, 0);
			label.SetValue(Grid.ColumnProperty, 0);
			label.SetValue(View.MarginProperty, new Thickness(0.0));
			bindingExtension3.Path = "Title";
			XamlServiceProvider xamlServiceProvider4 = new XamlServiceProvider();
			Type? typeFromHandle3 = typeof(IXamlTypeResolver);
			XmlNamespaceResolver xmlNamespaceResolver3 = new XmlNamespaceResolver();
			xmlNamespaceResolver3.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
			xmlNamespaceResolver3.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
			xmlNamespaceResolver3.Add("vm", "clr-namespace:Colibri.App.ViewModels.Home");
			xmlNamespaceResolver3.Add("local", "clr-namespace:Colibri.App.Features");
			xmlNamespaceResolver3.Add("icons", "clr-namespace:Colibri.App.Models");
			xmlNamespaceResolver3.Add("lblControls", "clr-namespace:Colibri.App.Controls.Label");
			xmlNamespaceResolver3.Add("controls", "clr-namespace:Colibri.App.Controls");
			xmlNamespaceResolver3.Add("toolkit", "http://schemas.microsoft.com/dotnet/2022/maui/toolkit");
			xamlServiceProvider4.Add(typeFromHandle3, new XamlTypeResolver(xmlNamespaceResolver3, typeof(_003CInitializeComponent_003E_anonXamlCDataTemplate_6).Assembly));
			BindingBase binding3 = ((IMarkupExtension<BindingBase>)bindingExtension3).ProvideValue((IServiceProvider)xamlServiceProvider4);
			label.SetBinding(Label.TextProperty, binding3);
			dynamicResourceExtension2.Key = "Default80";
			XamlServiceProvider xamlServiceProvider5 = new XamlServiceProvider();
			xamlServiceProvider5.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(145, 41)));
			DynamicResource dynamicResource2 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension2).ProvideValue((IServiceProvider)xamlServiceProvider5);
			((IDynamicResourceHandler)label).SetDynamicResource(Label.TextColorProperty, dynamicResource2.Key);
			label.SetValue(Label.FontSizeProperty, 14.0);
			label.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
			label.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Start);
			label.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
			bindingExtension4.Path = "IsItalic";
			XamlServiceProvider xamlServiceProvider6 = new XamlServiceProvider();
			Type? typeFromHandle4 = typeof(IXamlTypeResolver);
			XmlNamespaceResolver xmlNamespaceResolver4 = new XmlNamespaceResolver();
			xmlNamespaceResolver4.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
			xmlNamespaceResolver4.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
			xmlNamespaceResolver4.Add("vm", "clr-namespace:Colibri.App.ViewModels.Home");
			xmlNamespaceResolver4.Add("local", "clr-namespace:Colibri.App.Features");
			xmlNamespaceResolver4.Add("icons", "clr-namespace:Colibri.App.Models");
			xmlNamespaceResolver4.Add("lblControls", "clr-namespace:Colibri.App.Controls.Label");
			xmlNamespaceResolver4.Add("controls", "clr-namespace:Colibri.App.Controls");
			xmlNamespaceResolver4.Add("toolkit", "http://schemas.microsoft.com/dotnet/2022/maui/toolkit");
			xamlServiceProvider6.Add(typeFromHandle4, new XamlTypeResolver(xmlNamespaceResolver4, typeof(_003CInitializeComponent_003E_anonXamlCDataTemplate_6).Assembly));
			BindingBase binding4 = ((IMarkupExtension<BindingBase>)bindingExtension4).ProvideValue((IServiceProvider)xamlServiceProvider6);
			dataTrigger.Binding = binding4;
			dataTrigger.Value = "True";
			setter.Property = Label.FontAttributesProperty;
			setter.Value = "Italic";
			setter.Value = FontAttributes.Italic;
			dataTrigger.Setters.Add(setter);
			((ICollection<TriggerBase>)label.GetValue(VisualElement.TriggersProperty)).Add((TriggerBase)dataTrigger);
			grid.Children.Add(label);
			label2.SetValue(Grid.RowProperty, 1);
			label2.SetValue(Grid.ColumnProperty, 0);
			label2.SetValue(View.MarginProperty, new Thickness(0.0, 0.0, 0.0, 5.0));
			bindingExtension5.Path = "Description";
			XamlServiceProvider xamlServiceProvider7 = new XamlServiceProvider();
			Type? typeFromHandle5 = typeof(IXamlTypeResolver);
			XmlNamespaceResolver xmlNamespaceResolver5 = new XmlNamespaceResolver();
			xmlNamespaceResolver5.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
			xmlNamespaceResolver5.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
			xmlNamespaceResolver5.Add("vm", "clr-namespace:Colibri.App.ViewModels.Home");
			xmlNamespaceResolver5.Add("local", "clr-namespace:Colibri.App.Features");
			xmlNamespaceResolver5.Add("icons", "clr-namespace:Colibri.App.Models");
			xmlNamespaceResolver5.Add("lblControls", "clr-namespace:Colibri.App.Controls.Label");
			xmlNamespaceResolver5.Add("controls", "clr-namespace:Colibri.App.Controls");
			xmlNamespaceResolver5.Add("toolkit", "http://schemas.microsoft.com/dotnet/2022/maui/toolkit");
			xamlServiceProvider7.Add(typeFromHandle5, new XamlTypeResolver(xmlNamespaceResolver5, typeof(_003CInitializeComponent_003E_anonXamlCDataTemplate_6).Assembly));
			BindingBase binding5 = ((IMarkupExtension<BindingBase>)bindingExtension5).ProvideValue((IServiceProvider)xamlServiceProvider7);
			label2.SetBinding(Label.TextProperty, binding5);
			dynamicResourceExtension3.Key = "Default80";
			XamlServiceProvider xamlServiceProvider8 = new XamlServiceProvider();
			xamlServiceProvider8.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(162, 41)));
			DynamicResource dynamicResource3 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension3).ProvideValue((IServiceProvider)xamlServiceProvider8);
			((IDynamicResourceHandler)label2).SetDynamicResource(Label.TextColorProperty, dynamicResource3.Key);
			label2.SetValue(Label.FontSizeProperty, 12.0);
			label2.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
			label2.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Start);
			label2.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
			label2.SetValue(Label.LineBreakModeProperty, LineBreakMode.TailTruncation);
			bindingExtension6.Path = "IsItalic";
			XamlServiceProvider xamlServiceProvider9 = new XamlServiceProvider();
			Type? typeFromHandle6 = typeof(IXamlTypeResolver);
			XmlNamespaceResolver xmlNamespaceResolver6 = new XmlNamespaceResolver();
			xmlNamespaceResolver6.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
			xmlNamespaceResolver6.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
			xmlNamespaceResolver6.Add("vm", "clr-namespace:Colibri.App.ViewModels.Home");
			xmlNamespaceResolver6.Add("local", "clr-namespace:Colibri.App.Features");
			xmlNamespaceResolver6.Add("icons", "clr-namespace:Colibri.App.Models");
			xmlNamespaceResolver6.Add("lblControls", "clr-namespace:Colibri.App.Controls.Label");
			xmlNamespaceResolver6.Add("controls", "clr-namespace:Colibri.App.Controls");
			xmlNamespaceResolver6.Add("toolkit", "http://schemas.microsoft.com/dotnet/2022/maui/toolkit");
			xamlServiceProvider9.Add(typeFromHandle6, new XamlTypeResolver(xmlNamespaceResolver6, typeof(_003CInitializeComponent_003E_anonXamlCDataTemplate_6).Assembly));
			BindingBase binding6 = ((IMarkupExtension<BindingBase>)bindingExtension6).ProvideValue((IServiceProvider)xamlServiceProvider9);
			dataTrigger2.Binding = binding6;
			dataTrigger2.Value = "True";
			setter2.Property = Label.FontAttributesProperty;
			setter2.Value = "Italic";
			setter2.Value = FontAttributes.Italic;
			dataTrigger2.Setters.Add(setter2);
			((ICollection<TriggerBase>)label2.GetValue(VisualElement.TriggersProperty)).Add((TriggerBase)dataTrigger2);
			grid.Children.Add(label2);
			balanceLabel.SetValue(Grid.RowProperty, 0);
			balanceLabel.SetValue(Grid.RowSpanProperty, 2);
			balanceLabel.SetValue(Grid.ColumnProperty, 1);
			balanceLabel.SetValue(View.MarginProperty, new Thickness(0.0));
			bindingExtension7.Path = "Balance";
			XamlServiceProvider xamlServiceProvider10 = new XamlServiceProvider();
			Type? typeFromHandle7 = typeof(IXamlTypeResolver);
			XmlNamespaceResolver xmlNamespaceResolver7 = new XmlNamespaceResolver();
			xmlNamespaceResolver7.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
			xmlNamespaceResolver7.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
			xmlNamespaceResolver7.Add("vm", "clr-namespace:Colibri.App.ViewModels.Home");
			xmlNamespaceResolver7.Add("local", "clr-namespace:Colibri.App.Features");
			xmlNamespaceResolver7.Add("icons", "clr-namespace:Colibri.App.Models");
			xmlNamespaceResolver7.Add("lblControls", "clr-namespace:Colibri.App.Controls.Label");
			xmlNamespaceResolver7.Add("controls", "clr-namespace:Colibri.App.Controls");
			xmlNamespaceResolver7.Add("toolkit", "http://schemas.microsoft.com/dotnet/2022/maui/toolkit");
			xamlServiceProvider10.Add(typeFromHandle7, new XamlTypeResolver(xmlNamespaceResolver7, typeof(_003CInitializeComponent_003E_anonXamlCDataTemplate_6).Assembly));
			BindingBase binding7 = ((IMarkupExtension<BindingBase>)bindingExtension7).ProvideValue((IServiceProvider)xamlServiceProvider10);
			balanceLabel.SetBinding(BalanceLabel.BalanceValueProperty, binding7);
			bindingExtension8.Path = "MovementType";
			XamlServiceProvider xamlServiceProvider11 = new XamlServiceProvider();
			Type? typeFromHandle8 = typeof(IXamlTypeResolver);
			XmlNamespaceResolver xmlNamespaceResolver8 = new XmlNamespaceResolver();
			xmlNamespaceResolver8.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
			xmlNamespaceResolver8.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
			xmlNamespaceResolver8.Add("vm", "clr-namespace:Colibri.App.ViewModels.Home");
			xmlNamespaceResolver8.Add("local", "clr-namespace:Colibri.App.Features");
			xmlNamespaceResolver8.Add("icons", "clr-namespace:Colibri.App.Models");
			xmlNamespaceResolver8.Add("lblControls", "clr-namespace:Colibri.App.Controls.Label");
			xmlNamespaceResolver8.Add("controls", "clr-namespace:Colibri.App.Controls");
			xmlNamespaceResolver8.Add("toolkit", "http://schemas.microsoft.com/dotnet/2022/maui/toolkit");
			xamlServiceProvider11.Add(typeFromHandle8, new XamlTypeResolver(xmlNamespaceResolver8, typeof(_003CInitializeComponent_003E_anonXamlCDataTemplate_6).Assembly));
			BindingBase binding8 = ((IMarkupExtension<BindingBase>)bindingExtension8).ProvideValue((IServiceProvider)xamlServiceProvider11);
			balanceLabel.SetBinding(BalanceLabel.IsExitProperty, binding8);
			bindingExtension9.Path = "Status";
			XamlServiceProvider xamlServiceProvider12 = new XamlServiceProvider();
			Type? typeFromHandle9 = typeof(IXamlTypeResolver);
			XmlNamespaceResolver xmlNamespaceResolver9 = new XmlNamespaceResolver();
			xmlNamespaceResolver9.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
			xmlNamespaceResolver9.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
			xmlNamespaceResolver9.Add("vm", "clr-namespace:Colibri.App.ViewModels.Home");
			xmlNamespaceResolver9.Add("local", "clr-namespace:Colibri.App.Features");
			xmlNamespaceResolver9.Add("icons", "clr-namespace:Colibri.App.Models");
			xmlNamespaceResolver9.Add("lblControls", "clr-namespace:Colibri.App.Controls.Label");
			xmlNamespaceResolver9.Add("controls", "clr-namespace:Colibri.App.Controls");
			xmlNamespaceResolver9.Add("toolkit", "http://schemas.microsoft.com/dotnet/2022/maui/toolkit");
			xamlServiceProvider12.Add(typeFromHandle9, new XamlTypeResolver(xmlNamespaceResolver9, typeof(_003CInitializeComponent_003E_anonXamlCDataTemplate_6).Assembly));
			BindingBase binding9 = ((IMarkupExtension<BindingBase>)bindingExtension9).ProvideValue((IServiceProvider)xamlServiceProvider12);
			balanceLabel.SetBinding(BalanceLabel.StatusBalanceProperty, binding9);
			bindingExtension10.Path = "AllowsClarification";
			XamlServiceProvider xamlServiceProvider13 = new XamlServiceProvider();
			Type? typeFromHandle10 = typeof(IXamlTypeResolver);
			XmlNamespaceResolver xmlNamespaceResolver10 = new XmlNamespaceResolver();
			xmlNamespaceResolver10.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
			xmlNamespaceResolver10.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
			xmlNamespaceResolver10.Add("vm", "clr-namespace:Colibri.App.ViewModels.Home");
			xmlNamespaceResolver10.Add("local", "clr-namespace:Colibri.App.Features");
			xmlNamespaceResolver10.Add("icons", "clr-namespace:Colibri.App.Models");
			xmlNamespaceResolver10.Add("lblControls", "clr-namespace:Colibri.App.Controls.Label");
			xmlNamespaceResolver10.Add("controls", "clr-namespace:Colibri.App.Controls");
			xmlNamespaceResolver10.Add("toolkit", "http://schemas.microsoft.com/dotnet/2022/maui/toolkit");
			xamlServiceProvider13.Add(typeFromHandle10, new XamlTypeResolver(xmlNamespaceResolver10, typeof(_003CInitializeComponent_003E_anonXamlCDataTemplate_6).Assembly));
			BindingBase binding10 = ((IMarkupExtension<BindingBase>)bindingExtension10).ProvideValue((IServiceProvider)xamlServiceProvider13);
			balanceLabel.SetBinding(BalanceLabel.AllowsClarificationProperty, binding10);
			bindingExtension11.Path = "Currency";
			XamlServiceProvider xamlServiceProvider14 = new XamlServiceProvider();
			Type? typeFromHandle11 = typeof(IXamlTypeResolver);
			XmlNamespaceResolver xmlNamespaceResolver11 = new XmlNamespaceResolver();
			xmlNamespaceResolver11.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
			xmlNamespaceResolver11.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
			xmlNamespaceResolver11.Add("vm", "clr-namespace:Colibri.App.ViewModels.Home");
			xmlNamespaceResolver11.Add("local", "clr-namespace:Colibri.App.Features");
			xmlNamespaceResolver11.Add("icons", "clr-namespace:Colibri.App.Models");
			xmlNamespaceResolver11.Add("lblControls", "clr-namespace:Colibri.App.Controls.Label");
			xmlNamespaceResolver11.Add("controls", "clr-namespace:Colibri.App.Controls");
			xmlNamespaceResolver11.Add("toolkit", "http://schemas.microsoft.com/dotnet/2022/maui/toolkit");
			xamlServiceProvider14.Add(typeFromHandle11, new XamlTypeResolver(xmlNamespaceResolver11, typeof(_003CInitializeComponent_003E_anonXamlCDataTemplate_6).Assembly));
			BindingBase binding11 = ((IMarkupExtension<BindingBase>)bindingExtension11).ProvideValue((IServiceProvider)xamlServiceProvider14);
			balanceLabel.SetBinding(BalanceLabel.CurrencyProperty, binding11);
			balanceLabel.SetValue(View.HorizontalOptionsProperty, LayoutOptions.End);
			balanceLabel.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
			grid.Children.Add(balanceLabel);
			boxView.SetValue(Grid.RowProperty, 3);
			boxView.SetValue(Grid.ColumnSpanProperty, 2);
			boxView.SetValue(View.MarginProperty, new Thickness(0.0, 5.0, 0.0, 5.0));
			dynamicResourceExtension4.Key = "LineStyle";
			XamlServiceProvider xamlServiceProvider15 = new XamlServiceProvider();
			xamlServiceProvider15.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(192, 41)));
			DynamicResource dynamicResource4 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension4).ProvideValue((IServiceProvider)xamlServiceProvider15);
			((IDynamicResourceHandler)boxView).SetDynamicResource(VisualElement.StyleProperty, dynamicResource4.Key);
			grid.Children.Add(boxView);
			viewCell.View = grid;
			return viewCell;
		}
	}

	private readonly MovementsPageViewModel _vm;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private BasePage Root;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private CollectionView FiltersCollectionView;

	public MovementsPage(MovementsPageViewModel vm)
	{
		HideTabBar();
		HideNavBar();
		InitializeComponent();
		BindingContext = vm;
		_vm = vm;
	}

	public async Task LoadInitialDataAsync(Account account)
	{
		await _vm.LoadInitialDataAsync(account);
		await ScrollToSelectedCategoryAsync();
	}

	private async Task ScrollToSelectedCategoryAsync()
	{
		CategoryItem selectedCategory = _vm.Categories.FirstOrDefault((CategoryItem category) => category.IsSelected);
		if (selectedCategory != null)
		{
			await MainThread.InvokeOnMainThreadAsync(async () =>
			{
				await Task.Yield();
				FiltersCollectionView.ScrollTo(selectedCategory, null, ScrollToPosition.Center, animate: false);
				await Task.Delay(80);
				FiltersCollectionView.ScrollTo(selectedCategory, null, ScrollToPosition.Center, animate: false);
			});
		}
	}

	private async void OnCloseBottomSheetTapped(object sender, EventArgs e)
	{
		await Navigation.PopAsync();
	}

	protected override bool OnBackButtonPressed()
	{
		Dispatcher.Dispatch(() =>
		{
		});
		return true;
	}

	protected override void OnAppearing()
	{
		base.OnAppearing();
		ScrollToSelectedCategoryAsync();
	}

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	[MemberNotNull("Root")]
	[MemberNotNull("FiltersCollectionView")]
	private void InitializeComponent()
	{
		InvertedBoolConverter invertedBoolConverter = new InvertedBoolConverter();
		ResourceDictionary resourceDictionary = new ResourceDictionary();
		DynamicResourceExtension dynamicResourceExtension = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension2 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension3 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension4 = new DynamicResourceExtension();
		Label label = new Label();
		string value = "\uf057";
		DynamicResourceExtension dynamicResourceExtension5 = new DynamicResourceExtension();
		TapGestureRecognizer tapGestureRecognizer = new TapGestureRecognizer();
		Label label2 = new Label();
		Grid grid = new Grid();
		DynamicResourceExtension dynamicResourceExtension6 = new DynamicResourceExtension();
		BindingExtension bindingExtension = new BindingExtension();
		LinearItemsLayout linearItemsLayout = new LinearItemsLayout(ItemsLayoutOrientation.Horizontal);
		DataTemplate dataTemplate = new DataTemplate();
		CollectionView collectionView = new CollectionView();
		Grid grid2 = new Grid();
		DynamicResourceExtension dynamicResourceExtension7 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension8 = new DynamicResourceExtension();
		BindingExtension bindingExtension2 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension9 = new DynamicResourceExtension();
		DataTemplate dataTemplate2 = new DataTemplate();
		DataTemplate dataTemplate3 = new DataTemplate();
		ListView listView = new ListView();
		StackLayout stackLayout = new StackLayout();
		DynamicResourceExtension dynamicResourceExtension10 = new DynamicResourceExtension();
		BindingExtension bindingExtension3 = new BindingExtension();
		BindingExtension bindingExtension4 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension11 = new DynamicResourceExtension();
		Button button = new Button();
		StackLayout stackLayout2 = new StackLayout();
		Grid grid3 = new Grid();
		Grid grid4 = new Grid();
		MovementsPage movementsPage;
		NameScope nameScope = (NameScope)(NameScope.GetNameScope(movementsPage = this) ?? new NameScope());
		NameScope.SetNameScope(movementsPage, nameScope);
		((INameScope)nameScope).RegisterName("Root", (object)movementsPage);
		if (movementsPage.StyleId == null)
		{
			movementsPage.StyleId = "Root";
		}
		grid4.transientNamescope = nameScope;
		grid.transientNamescope = nameScope;
		label.transientNamescope = nameScope;
		label2.transientNamescope = nameScope;
		tapGestureRecognizer.transientNamescope = nameScope;
		grid2.transientNamescope = nameScope;
		collectionView.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("FiltersCollectionView", (object)collectionView);
		if (collectionView.StyleId == null)
		{
			collectionView.StyleId = "FiltersCollectionView";
		}
		grid3.transientNamescope = nameScope;
		stackLayout.transientNamescope = nameScope;
		listView.transientNamescope = nameScope;
		stackLayout2.transientNamescope = nameScope;
		button.transientNamescope = nameScope;
		Root = movementsPage;
		FiltersCollectionView = collectionView;
		movementsPage.Resources = resourceDictionary;
		ICommunityToolkitValueConverter value2 = ((IMarkupExtension<ICommunityToolkitValueConverter>)invertedBoolConverter).ProvideValue((IServiceProvider)null);
		resourceDictionary.Add("InvertedBoolConverter", value2);
		movementsPage.Resources = resourceDictionary;
		grid4.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star)));
		dynamicResourceExtension.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider = new XamlServiceProvider();
		xamlServiceProvider.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(18, 40)));
		DynamicResource dynamicResource = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension).ProvideValue((IServiceProvider)xamlServiceProvider);
		((IDynamicResourceHandler)grid4).SetDynamicResource(VisualElement.BackgroundProperty, dynamicResource.Key);
		grid.SetValue(Grid.RowProperty, 0);
		grid.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Auto), new ColumnDefinition(GridLength.Star)));
		grid.SetValue(View.MarginProperty, new Thickness(0.0));
		dynamicResourceExtension2.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider2 = new XamlServiceProvider();
		xamlServiceProvider2.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(23, 13)));
		DynamicResource dynamicResource2 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension2).ProvideValue((IServiceProvider)xamlServiceProvider2);
		((IDynamicResourceHandler)grid).SetDynamicResource(VisualElement.BackgroundProperty, dynamicResource2.Key);
		label.SetValue(Grid.ColumnProperty, 0);
		dynamicResourceExtension3.Key = "LBTMV";
		XamlServiceProvider xamlServiceProvider3 = new XamlServiceProvider();
		xamlServiceProvider3.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(27, 17)));
		DynamicResource dynamicResource3 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension3).ProvideValue((IServiceProvider)xamlServiceProvider3);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextProperty, dynamicResource3.Key);
		label.SetValue(Label.FontSizeProperty, 20.0);
		label.SetValue(View.MarginProperty, new Thickness(20.0));
		dynamicResourceExtension4.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider4 = new XamlServiceProvider();
		xamlServiceProvider4.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(30, 17)));
		DynamicResource dynamicResource4 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension4).ProvideValue((IServiceProvider)xamlServiceProvider4);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextColorProperty, dynamicResource4.Key);
		label.SetValue(VisualElement.BackgroundProperty, Brush.Transparent);
		label.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Start);
		label.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		label.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		grid.Children.Add(label);
		label2.SetValue(Grid.ColumnProperty, 2);
		label2.SetValue(Label.TextProperty, value);
		label2.SetValue(Label.FontFamilyProperty, "FASolid");
		label2.SetValue(Label.FontSizeProperty, 20.0);
		label2.SetValue(View.HorizontalOptionsProperty, LayoutOptions.End);
		label2.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		dynamicResourceExtension5.Key = "Default70";
		XamlServiceProvider xamlServiceProvider5 = new XamlServiceProvider();
		xamlServiceProvider5.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(43, 17)));
		DynamicResource dynamicResource5 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension5).ProvideValue((IServiceProvider)xamlServiceProvider5);
		((IDynamicResourceHandler)label2).SetDynamicResource(Label.TextColorProperty, dynamicResource5.Key);
		label2.SetValue(View.MarginProperty, new Thickness(0.0));
		label2.SetValue(Label.PaddingProperty, new Thickness(20.0));
		label2.SetValue(VisualElement.BackgroundProperty, Brush.Transparent);
		label2.SetValue(Element.AutomationIdProperty, "LblCloseBtmSheet-Movements");
		tapGestureRecognizer.Tapped += movementsPage.OnCloseBottomSheetTapped;
		label2.GestureRecognizers.Add(tapGestureRecognizer);
		grid.Children.Add(label2);
		grid4.Children.Add(grid);
		grid2.SetValue(Grid.RowProperty, 1);
		grid2.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto)));
		grid2.SetValue(Microsoft.Maui.Controls.Layout.PaddingProperty, new Thickness(20.0, 0.0));
		dynamicResourceExtension6.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider6 = new XamlServiceProvider();
		xamlServiceProvider6.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(57, 15)));
		DynamicResource dynamicResource6 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension6).ProvideValue((IServiceProvider)xamlServiceProvider6);
		((IDynamicResourceHandler)grid2).SetDynamicResource(VisualElement.BackgroundProperty, dynamicResource6.Key);
		bindingExtension.Path = "Categories";
		XamlServiceProvider xamlServiceProvider7 = new XamlServiceProvider();
		Type? typeFromHandle = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver = new XmlNamespaceResolver();
		xmlNamespaceResolver.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xmlNamespaceResolver.Add("vm", "clr-namespace:Colibri.App.ViewModels.Home");
		xmlNamespaceResolver.Add("local", "clr-namespace:Colibri.App.Features");
		xmlNamespaceResolver.Add("icons", "clr-namespace:Colibri.App.Models");
		xmlNamespaceResolver.Add("lblControls", "clr-namespace:Colibri.App.Controls.Label");
		xmlNamespaceResolver.Add("controls", "clr-namespace:Colibri.App.Controls");
		xmlNamespaceResolver.Add("toolkit", "http://schemas.microsoft.com/dotnet/2022/maui/toolkit");
		xamlServiceProvider7.Add(typeFromHandle, new XamlTypeResolver(xmlNamespaceResolver, typeof(MovementsPage).Assembly));
		BindingBase binding = ((IMarkupExtension<BindingBase>)bindingExtension).ProvideValue((IServiceProvider)xamlServiceProvider7);
		collectionView.SetBinding(ItemsView.ItemsSourceProperty, binding);
		collectionView.SetValue(ItemsView.HorizontalScrollBarVisibilityProperty, ScrollBarVisibility.Never);
		collectionView.SetValue(View.VerticalOptionsProperty, LayoutOptions.Start);
		collectionView.SetValue(VisualElement.HeightRequestProperty, 50.0);
		linearItemsLayout.SetValue(LinearItemsLayout.ItemSpacingProperty, 12.0);
		collectionView.SetValue(StructuredItemsView.ItemsLayoutProperty, linearItemsLayout);
		NameScope _scope0 = nameScope;
		NameScope _scope1 = nameScope;
		NameScope _scope2 = nameScope;
		NameScope _scope3 = nameScope;
		NameScope _scope4 = nameScope;
		NameScope _scope5 = nameScope;
		NameScope _scope6 = nameScope;
		NameScope _scope7 = nameScope;
		NameScope _scope8 = nameScope;
		NameScope _scope9 = nameScope;
		NameScope _scope10 = nameScope;
		NameScope _scope11 = nameScope;
		NameScope _scope12 = nameScope;
		NameScope _scope13 = nameScope;
		NameScope _scope14 = nameScope;
		NameScope _scope15 = nameScope;
		NameScope _scope16 = nameScope;
		NameScope _scope17 = nameScope;
		NameScope _scope18 = nameScope;
		NameScope _scope19 = nameScope;
		NameScope _scope20 = nameScope;
		NameScope _scope21 = nameScope;
		NameScope _scope22 = nameScope;
		NameScope _scope23 = nameScope;
		NameScope _scope24 = nameScope;
		NameScope _scope25 = nameScope;
		NameScope _scope26 = nameScope;
		NameScope _scope27 = nameScope;
		NameScope _scope28 = nameScope;
		NameScope _scope29 = nameScope;
		NameScope _scope30 = nameScope;
		NameScope _scope31 = nameScope;
		NameScope _scope32 = nameScope;
		NameScope _scope33 = nameScope;
		NameScope _scope34 = nameScope;
		NameScope _scope35 = nameScope;
		NameScope _scope36 = nameScope;
		NameScope _scope37 = nameScope;
		NameScope _scope38 = nameScope;
		NameScope _scope39 = nameScope;
		NameScope _scope40 = nameScope;
		NameScope _scope41 = nameScope;
		NameScope _scope42 = nameScope;
		NameScope _scope43 = nameScope;
		NameScope _scope44 = nameScope;
		NameScope _scope45 = nameScope;
		NameScope _scope46 = nameScope;
		NameScope _scope47 = nameScope;
		NameScope _scope48 = nameScope;
		NameScope _scope49 = nameScope;
		NameScope _scope50 = nameScope;
		NameScope _scope51 = nameScope;
		NameScope _scope52 = nameScope;
		NameScope _scope53 = nameScope;
		NameScope _scope54 = nameScope;
		NameScope _scope55 = nameScope;
		NameScope _scope56 = nameScope;
		NameScope _scope57 = nameScope;
		NameScope _scope58 = nameScope;
		NameScope _scope59 = nameScope;
		NameScope _scope60 = nameScope;
		NameScope _scope61 = nameScope;
		NameScope _scope62 = nameScope;
		NameScope _scope63 = nameScope;
		NameScope _scope64 = nameScope;
		NameScope _scope65 = nameScope;
		NameScope _scope66 = nameScope;
		NameScope _scope67 = nameScope;
		NameScope _scope68 = nameScope;
		NameScope _scope69 = nameScope;
		NameScope _scope70 = nameScope;
		NameScope _scope71 = nameScope;
		NameScope _scope72 = nameScope;
		NameScope _scope73 = nameScope;
		NameScope _scope74 = nameScope;
		NameScope _scope75 = nameScope;
		NameScope _scope76 = nameScope;
		NameScope _scope77 = nameScope;
		NameScope _scope78 = nameScope;
		NameScope _scope79 = nameScope;
		NameScope _scope80 = nameScope;
		NameScope _scope81 = nameScope;
		NameScope _scope82 = nameScope;
		NameScope _scope83 = nameScope;
		NameScope _scope84 = nameScope;
		NameScope _scope85 = nameScope;
		NameScope _scope86 = nameScope;
		NameScope _scope87 = nameScope;
		NameScope _scope88 = nameScope;
		NameScope _scope89 = nameScope;
		NameScope _scope90 = nameScope;
		NameScope _scope91 = nameScope;
		NameScope _scope92 = nameScope;
		NameScope _scope93 = nameScope;
		NameScope _scope94 = nameScope;
		NameScope _scope95 = nameScope;
		object[] array = new object[0 + 5];
		array[0] = dataTemplate;
		array[1] = collectionView;
		array[2] = grid2;
		array[3] = grid4;
		array[4] = movementsPage;
		object[] parentValues = array;
		MovementsPage root = movementsPage;
		dataTemplate.LoadTemplate = () =>
		{
			NameScope nameScope2 = _scope0;
			NameScope nameScope3 = _scope1;
			NameScope nameScope4 = _scope2;
			NameScope nameScope5 = _scope3;
			NameScope nameScope6 = _scope4;
			NameScope nameScope7 = _scope5;
			NameScope nameScope8 = _scope6;
			NameScope nameScope9 = _scope7;
			NameScope nameScope10 = _scope8;
			NameScope nameScope11 = _scope9;
			NameScope nameScope12 = _scope10;
			NameScope nameScope13 = _scope11;
			NameScope nameScope14 = _scope12;
			NameScope nameScope15 = _scope13;
			NameScope nameScope16 = _scope14;
			NameScope nameScope17 = _scope15;
			NameScope nameScope18 = _scope16;
			NameScope nameScope19 = _scope17;
			NameScope nameScope20 = _scope18;
			NameScope nameScope21 = _scope19;
			NameScope nameScope22 = _scope20;
			NameScope nameScope23 = _scope21;
			NameScope nameScope24 = _scope22;
			NameScope nameScope25 = _scope23;
			NameScope nameScope26 = _scope24;
			NameScope nameScope27 = _scope25;
			NameScope nameScope28 = _scope26;
			NameScope nameScope29 = _scope27;
			NameScope nameScope30 = _scope28;
			NameScope nameScope31 = _scope29;
			NameScope nameScope32 = _scope30;
			NameScope nameScope33 = _scope31;
			NameScope nameScope34 = _scope32;
			NameScope nameScope35 = _scope33;
			NameScope nameScope36 = _scope34;
			NameScope nameScope37 = _scope35;
			NameScope nameScope38 = _scope36;
			NameScope nameScope39 = _scope37;
			NameScope nameScope40 = _scope38;
			NameScope nameScope41 = _scope39;
			NameScope nameScope42 = _scope40;
			NameScope nameScope43 = _scope41;
			NameScope nameScope44 = _scope42;
			NameScope nameScope45 = _scope43;
			NameScope nameScope46 = _scope44;
			NameScope nameScope47 = _scope45;
			NameScope nameScope48 = _scope46;
			NameScope nameScope49 = _scope47;
			NameScope nameScope50 = _scope48;
			NameScope nameScope51 = _scope49;
			NameScope nameScope52 = _scope50;
			NameScope nameScope53 = _scope51;
			NameScope nameScope54 = _scope52;
			NameScope nameScope55 = _scope53;
			NameScope nameScope56 = _scope54;
			NameScope nameScope57 = _scope55;
			NameScope nameScope58 = _scope56;
			NameScope nameScope59 = _scope57;
			NameScope nameScope60 = _scope58;
			NameScope nameScope61 = _scope59;
			NameScope nameScope62 = _scope60;
			NameScope nameScope63 = _scope61;
			NameScope nameScope64 = _scope62;
			NameScope nameScope65 = _scope63;
			NameScope nameScope66 = _scope64;
			NameScope nameScope67 = _scope65;
			NameScope nameScope68 = _scope66;
			NameScope nameScope69 = _scope67;
			NameScope nameScope70 = _scope68;
			NameScope nameScope71 = _scope69;
			NameScope nameScope72 = _scope70;
			NameScope nameScope73 = _scope71;
			NameScope nameScope74 = _scope72;
			NameScope nameScope75 = _scope73;
			NameScope nameScope76 = _scope74;
			NameScope nameScope77 = _scope75;
			NameScope nameScope78 = _scope76;
			NameScope nameScope79 = _scope77;
			NameScope nameScope80 = _scope78;
			NameScope nameScope81 = _scope79;
			NameScope nameScope82 = _scope80;
			NameScope nameScope83 = _scope81;
			NameScope nameScope84 = _scope82;
			NameScope nameScope85 = _scope83;
			NameScope nameScope86 = _scope84;
			NameScope nameScope87 = _scope85;
			NameScope nameScope88 = _scope86;
			NameScope nameScope89 = _scope87;
			NameScope nameScope90 = _scope88;
			NameScope nameScope91 = _scope89;
			NameScope nameScope92 = _scope90;
			NameScope nameScope93 = _scope91;
			NameScope nameScope94 = _scope92;
			NameScope nameScope95 = _scope93;
			NameScope nameScope96 = _scope94;
			NameScope nameScope97 = _scope95;
			BindingExtension bindingExtension5 = new BindingExtension();
			BindingExtension bindingExtension6 = new BindingExtension();
			DynamicResourceExtension dynamicResourceExtension12 = new DynamicResourceExtension();
			DynamicResourceExtension dynamicResourceExtension13 = new DynamicResourceExtension();
			DynamicResourceExtension dynamicResourceExtension14 = new DynamicResourceExtension();
			DynamicResourceExtension dynamicResourceExtension15 = new DynamicResourceExtension();
			ReferenceExtension referenceExtension = new ReferenceExtension();
			BindingExtension bindingExtension7 = new BindingExtension();
			BindingExtension bindingExtension8 = new BindingExtension();
			Badge badge = new Badge();
			NameScope nameScope98 = new NameScope();
			NameScope.SetNameScope(badge, nameScope98);
			bindingExtension5.Path = "Description";
			XamlServiceProvider xamlServiceProvider16 = new XamlServiceProvider();
			Type? typeFromHandle5 = typeof(IXamlTypeResolver);
			XmlNamespaceResolver xmlNamespaceResolver5 = new XmlNamespaceResolver();
			xmlNamespaceResolver5.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
			xmlNamespaceResolver5.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
			xmlNamespaceResolver5.Add("vm", "clr-namespace:Colibri.App.ViewModels.Home");
			xmlNamespaceResolver5.Add("local", "clr-namespace:Colibri.App.Features");
			xmlNamespaceResolver5.Add("icons", "clr-namespace:Colibri.App.Models");
			xmlNamespaceResolver5.Add("lblControls", "clr-namespace:Colibri.App.Controls.Label");
			xmlNamespaceResolver5.Add("controls", "clr-namespace:Colibri.App.Controls");
			xmlNamespaceResolver5.Add("toolkit", "http://schemas.microsoft.com/dotnet/2022/maui/toolkit");
			xamlServiceProvider16.Add(typeFromHandle5, new XamlTypeResolver(xmlNamespaceResolver5, typeof(_003CInitializeComponent_003E_anonXamlCDataTemplate_4).Assembly));
			BindingBase binding5 = ((IMarkupExtension<BindingBase>)bindingExtension5).ProvideValue((IServiceProvider)xamlServiceProvider16);
			badge.SetBinding(Badge.TextProperty, binding5);
			badge.SetValue(Badge.IsSelectableProperty, true);
			bindingExtension6.Path = "IsSelected";
			XamlServiceProvider xamlServiceProvider17 = new XamlServiceProvider();
			Type? typeFromHandle6 = typeof(IXamlTypeResolver);
			XmlNamespaceResolver xmlNamespaceResolver6 = new XmlNamespaceResolver();
			xmlNamespaceResolver6.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
			xmlNamespaceResolver6.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
			xmlNamespaceResolver6.Add("vm", "clr-namespace:Colibri.App.ViewModels.Home");
			xmlNamespaceResolver6.Add("local", "clr-namespace:Colibri.App.Features");
			xmlNamespaceResolver6.Add("icons", "clr-namespace:Colibri.App.Models");
			xmlNamespaceResolver6.Add("lblControls", "clr-namespace:Colibri.App.Controls.Label");
			xmlNamespaceResolver6.Add("controls", "clr-namespace:Colibri.App.Controls");
			xmlNamespaceResolver6.Add("toolkit", "http://schemas.microsoft.com/dotnet/2022/maui/toolkit");
			xamlServiceProvider17.Add(typeFromHandle6, new XamlTypeResolver(xmlNamespaceResolver6, typeof(_003CInitializeComponent_003E_anonXamlCDataTemplate_4).Assembly));
			BindingBase binding6 = ((IMarkupExtension<BindingBase>)bindingExtension6).ProvideValue((IServiceProvider)xamlServiceProvider17);
			badge.SetBinding(Badge.IsSelectedProperty, binding6);
			badge.SetValue(Badge.AutoHeightSizeProperty, false);
			badge.SetValue(Badge.HeightSizeProperty, 36.0);
			badge.SetValue(Badge.SizeProperty, 88.0);
			badge.SetValue(Badge.BorderPaddingProperty, new Thickness(14.0, 6.0));
			dynamicResourceExtension12.Key = "Primary10";
			XamlServiceProvider xamlServiceProvider18 = new XamlServiceProvider();
			xamlServiceProvider18.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(80, 29)));
			DynamicResource dynamicResource12 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension12).ProvideValue((IServiceProvider)xamlServiceProvider18);
			((IDynamicResourceHandler)badge).SetDynamicResource(Badge.BackgroundColorProperty, dynamicResource12.Key);
			dynamicResourceExtension13.Key = "Default60";
			XamlServiceProvider xamlServiceProvider19 = new XamlServiceProvider();
			xamlServiceProvider19.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(81, 29)));
			DynamicResource dynamicResource13 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension13).ProvideValue((IServiceProvider)xamlServiceProvider19);
			((IDynamicResourceHandler)badge).SetDynamicResource(Badge.TextColorProperty, dynamicResource13.Key);
			dynamicResourceExtension14.Key = "Primary50";
			XamlServiceProvider xamlServiceProvider20 = new XamlServiceProvider();
			xamlServiceProvider20.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(82, 29)));
			DynamicResource dynamicResource14 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension14).ProvideValue((IServiceProvider)xamlServiceProvider20);
			((IDynamicResourceHandler)badge).SetDynamicResource(Badge.SelectedBackgroundColorProperty, dynamicResource14.Key);
			dynamicResourceExtension15.Key = "Default10";
			XamlServiceProvider xamlServiceProvider21 = new XamlServiceProvider();
			xamlServiceProvider21.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(83, 29)));
			DynamicResource dynamicResource15 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension15).ProvideValue((IServiceProvider)xamlServiceProvider21);
			((IDynamicResourceHandler)badge).SetDynamicResource(Badge.SelectedTextColorProperty, dynamicResource15.Key);
			referenceExtension.Name = "Root";
			XamlServiceProvider xamlServiceProvider22 = new XamlServiceProvider();
			Type? typeFromHandle7 = typeof(IProvideValueTarget);
			int num;
			object[] array4 = new object[(num = parentValues.Length) + 2];
			Array.Copy(parentValues, 0, array4, 2, num);
			array4[0] = bindingExtension7;
			array4[1] = badge;
			object service;
			xamlServiceProvider22.Add(typeFromHandle7, service = new SimpleValueTargetProvider(array4, typeof(BindingExtension).GetRuntimeProperty("Source"), new NameScope[8] { nameScope98, nameScope98, nameScope98, nameScope61, nameScope51, nameScope45, nameScope8, nameScope2 }, root));
			xamlServiceProvider22.Add(typeof(IReferenceProvider), service);
			xamlServiceProvider22.Add(typeof(IRootObjectProvider), service);
			object source = ((IMarkupExtension)referenceExtension).ProvideValue((IServiceProvider)xamlServiceProvider22);
			bindingExtension7.Source = source;
			bindingExtension7.Path = "BindingContext.SelectCategoryCommand";
			XamlServiceProvider xamlServiceProvider23 = new XamlServiceProvider();
			Type? typeFromHandle8 = typeof(IXamlTypeResolver);
			XmlNamespaceResolver xmlNamespaceResolver7 = new XmlNamespaceResolver();
			xmlNamespaceResolver7.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
			xmlNamespaceResolver7.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
			xmlNamespaceResolver7.Add("vm", "clr-namespace:Colibri.App.ViewModels.Home");
			xmlNamespaceResolver7.Add("local", "clr-namespace:Colibri.App.Features");
			xmlNamespaceResolver7.Add("icons", "clr-namespace:Colibri.App.Models");
			xmlNamespaceResolver7.Add("lblControls", "clr-namespace:Colibri.App.Controls.Label");
			xmlNamespaceResolver7.Add("controls", "clr-namespace:Colibri.App.Controls");
			xmlNamespaceResolver7.Add("toolkit", "http://schemas.microsoft.com/dotnet/2022/maui/toolkit");
			xamlServiceProvider23.Add(typeFromHandle8, new XamlTypeResolver(xmlNamespaceResolver7, typeof(_003CInitializeComponent_003E_anonXamlCDataTemplate_4).Assembly));
			BindingBase binding7 = ((IMarkupExtension<BindingBase>)bindingExtension7).ProvideValue((IServiceProvider)xamlServiceProvider23);
			badge.SetBinding(Badge.CommandProperty, binding7);
			bindingExtension8.Path = ".";
			XamlServiceProvider xamlServiceProvider24 = new XamlServiceProvider();
			Type? typeFromHandle9 = typeof(IXamlTypeResolver);
			XmlNamespaceResolver xmlNamespaceResolver8 = new XmlNamespaceResolver();
			xmlNamespaceResolver8.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
			xmlNamespaceResolver8.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
			xmlNamespaceResolver8.Add("vm", "clr-namespace:Colibri.App.ViewModels.Home");
			xmlNamespaceResolver8.Add("local", "clr-namespace:Colibri.App.Features");
			xmlNamespaceResolver8.Add("icons", "clr-namespace:Colibri.App.Models");
			xmlNamespaceResolver8.Add("lblControls", "clr-namespace:Colibri.App.Controls.Label");
			xmlNamespaceResolver8.Add("controls", "clr-namespace:Colibri.App.Controls");
			xmlNamespaceResolver8.Add("toolkit", "http://schemas.microsoft.com/dotnet/2022/maui/toolkit");
			xamlServiceProvider24.Add(typeFromHandle9, new XamlTypeResolver(xmlNamespaceResolver8, typeof(_003CInitializeComponent_003E_anonXamlCDataTemplate_4).Assembly));
			BindingBase binding8 = ((IMarkupExtension<BindingBase>)bindingExtension8).ProvideValue((IServiceProvider)xamlServiceProvider24);
			badge.SetBinding(Badge.CommandParameterProperty, binding8);
			return badge;
		};
		collectionView.SetValue(ItemsView.ItemTemplateProperty, dataTemplate);
		grid2.Children.Add(collectionView);
		grid4.Children.Add(grid2);
		grid3.SetValue(Grid.RowProperty, 2);
		grid3.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Star), new RowDefinition(GridLength.Auto)));
		grid3.SetValue(View.MarginProperty, new Thickness(20.0, 0.0));
		dynamicResourceExtension7.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider8 = new XamlServiceProvider();
		xamlServiceProvider8.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(94, 17)));
		DynamicResource dynamicResource7 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension7).ProvideValue((IServiceProvider)xamlServiceProvider8);
		((IDynamicResourceHandler)grid3).SetDynamicResource(VisualElement.BackgroundProperty, dynamicResource7.Key);
		stackLayout.SetValue(Grid.RowProperty, 0);
		stackLayout.SetValue(StackLayout.OrientationProperty, StackOrientation.Vertical);
		dynamicResourceExtension8.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider9 = new XamlServiceProvider();
		xamlServiceProvider9.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(98, 17)));
		DynamicResource dynamicResource8 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension8).ProvideValue((IServiceProvider)xamlServiceProvider9);
		((IDynamicResourceHandler)stackLayout).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource8.Key);
		bindingExtension2.Path = "FilteredMovements";
		XamlServiceProvider xamlServiceProvider10 = new XamlServiceProvider();
		Type? typeFromHandle2 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver2 = new XmlNamespaceResolver();
		xmlNamespaceResolver2.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver2.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xmlNamespaceResolver2.Add("vm", "clr-namespace:Colibri.App.ViewModels.Home");
		xmlNamespaceResolver2.Add("local", "clr-namespace:Colibri.App.Features");
		xmlNamespaceResolver2.Add("icons", "clr-namespace:Colibri.App.Models");
		xmlNamespaceResolver2.Add("lblControls", "clr-namespace:Colibri.App.Controls.Label");
		xmlNamespaceResolver2.Add("controls", "clr-namespace:Colibri.App.Controls");
		xmlNamespaceResolver2.Add("toolkit", "http://schemas.microsoft.com/dotnet/2022/maui/toolkit");
		xamlServiceProvider10.Add(typeFromHandle2, new XamlTypeResolver(xmlNamespaceResolver2, typeof(MovementsPage).Assembly));
		BindingBase binding2 = ((IMarkupExtension<BindingBase>)bindingExtension2).ProvideValue((IServiceProvider)xamlServiceProvider10);
		listView.SetBinding(ItemsView<Cell>.ItemsSourceProperty, binding2);
		listView.SetValue(ListView.IsGroupingEnabledProperty, true);
		listView.SetValue(ListView.HasUnevenRowsProperty, true);
		listView.SetValue(ListView.SeparatorVisibilityProperty, SeparatorVisibility.None);
		listView.SetValue(ListView.SelectionModeProperty, ListViewSelectionMode.None);
		dynamicResourceExtension9.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider11 = new XamlServiceProvider();
		xamlServiceProvider11.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(105, 21)));
		DynamicResource dynamicResource9 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension9).ProvideValue((IServiceProvider)xamlServiceProvider11);
		((IDynamicResourceHandler)listView).SetDynamicResource(VisualElement.BackgroundProperty, dynamicResource9.Key);
		NameScope _scope96 = nameScope;
		NameScope _scope97 = nameScope;
		NameScope _scope98 = nameScope;
		NameScope _scope99 = nameScope;
		NameScope _scope100 = nameScope;
		NameScope _scope101 = nameScope;
		NameScope _scope102 = nameScope;
		NameScope _scope103 = nameScope;
		NameScope _scope104 = nameScope;
		NameScope _scope105 = nameScope;
		NameScope _scope106 = nameScope;
		NameScope _scope107 = nameScope;
		NameScope _scope108 = nameScope;
		NameScope _scope109 = nameScope;
		NameScope _scope110 = nameScope;
		NameScope _scope111 = nameScope;
		NameScope _scope112 = nameScope;
		NameScope _scope113 = nameScope;
		NameScope _scope114 = nameScope;
		NameScope _scope115 = nameScope;
		NameScope _scope116 = nameScope;
		NameScope _scope117 = nameScope;
		NameScope _scope118 = nameScope;
		NameScope _scope119 = nameScope;
		NameScope _scope120 = nameScope;
		NameScope _scope121 = nameScope;
		NameScope _scope122 = nameScope;
		NameScope _scope123 = nameScope;
		NameScope _scope124 = nameScope;
		NameScope _scope125 = nameScope;
		NameScope _scope126 = nameScope;
		NameScope _scope127 = nameScope;
		NameScope _scope128 = nameScope;
		NameScope _scope129 = nameScope;
		NameScope _scope130 = nameScope;
		NameScope _scope131 = nameScope;
		NameScope _scope132 = nameScope;
		NameScope _scope133 = nameScope;
		NameScope _scope134 = nameScope;
		NameScope _scope135 = nameScope;
		NameScope _scope136 = nameScope;
		NameScope _scope137 = nameScope;
		NameScope _scope138 = nameScope;
		NameScope _scope139 = nameScope;
		NameScope _scope140 = nameScope;
		NameScope _scope141 = nameScope;
		NameScope _scope142 = nameScope;
		NameScope _scope143 = nameScope;
		NameScope _scope144 = nameScope;
		NameScope _scope145 = nameScope;
		NameScope _scope146 = nameScope;
		NameScope _scope147 = nameScope;
		NameScope _scope148 = nameScope;
		NameScope _scope149 = nameScope;
		NameScope _scope150 = nameScope;
		NameScope _scope151 = nameScope;
		NameScope _scope152 = nameScope;
		NameScope _scope153 = nameScope;
		NameScope _scope154 = nameScope;
		NameScope _scope155 = nameScope;
		NameScope _scope156 = nameScope;
		NameScope _scope157 = nameScope;
		NameScope _scope158 = nameScope;
		NameScope _scope159 = nameScope;
		NameScope _scope160 = nameScope;
		NameScope _scope161 = nameScope;
		NameScope _scope162 = nameScope;
		NameScope _scope163 = nameScope;
		NameScope _scope164 = nameScope;
		NameScope _scope165 = nameScope;
		NameScope _scope166 = nameScope;
		NameScope _scope167 = nameScope;
		NameScope _scope168 = nameScope;
		NameScope _scope169 = nameScope;
		NameScope _scope170 = nameScope;
		NameScope _scope171 = nameScope;
		NameScope _scope172 = nameScope;
		NameScope _scope173 = nameScope;
		NameScope _scope174 = nameScope;
		NameScope _scope175 = nameScope;
		NameScope _scope176 = nameScope;
		NameScope _scope177 = nameScope;
		NameScope _scope178 = nameScope;
		NameScope _scope179 = nameScope;
		NameScope _scope180 = nameScope;
		NameScope _scope181 = nameScope;
		NameScope _scope182 = nameScope;
		NameScope _scope183 = nameScope;
		NameScope _scope184 = nameScope;
		NameScope _scope185 = nameScope;
		NameScope _scope186 = nameScope;
		NameScope _scope187 = nameScope;
		NameScope _scope188 = nameScope;
		NameScope _scope189 = nameScope;
		NameScope _scope190 = nameScope;
		NameScope _scope191 = nameScope;
		object[] array2 = new object[0 + 6];
		array2[0] = dataTemplate2;
		array2[1] = listView;
		array2[2] = stackLayout;
		array2[3] = grid3;
		array2[4] = grid4;
		array2[5] = movementsPage;
		object[] parentValues2 = array2;
		MovementsPage root2 = movementsPage;
		dataTemplate2.LoadTemplate = () =>
		{
			NameScope nameScope2 = _scope96;
			NameScope nameScope3 = _scope97;
			NameScope nameScope4 = _scope98;
			NameScope nameScope5 = _scope99;
			NameScope nameScope6 = _scope100;
			NameScope nameScope7 = _scope101;
			NameScope nameScope8 = _scope102;
			NameScope nameScope9 = _scope103;
			NameScope nameScope10 = _scope104;
			NameScope nameScope11 = _scope105;
			NameScope nameScope12 = _scope106;
			NameScope nameScope13 = _scope107;
			NameScope nameScope14 = _scope108;
			NameScope nameScope15 = _scope109;
			NameScope nameScope16 = _scope110;
			NameScope nameScope17 = _scope111;
			NameScope nameScope18 = _scope112;
			NameScope nameScope19 = _scope113;
			NameScope nameScope20 = _scope114;
			NameScope nameScope21 = _scope115;
			NameScope nameScope22 = _scope116;
			NameScope nameScope23 = _scope117;
			NameScope nameScope24 = _scope118;
			NameScope nameScope25 = _scope119;
			NameScope nameScope26 = _scope120;
			NameScope nameScope27 = _scope121;
			NameScope nameScope28 = _scope122;
			NameScope nameScope29 = _scope123;
			NameScope nameScope30 = _scope124;
			NameScope nameScope31 = _scope125;
			NameScope nameScope32 = _scope126;
			NameScope nameScope33 = _scope127;
			NameScope nameScope34 = _scope128;
			NameScope nameScope35 = _scope129;
			NameScope nameScope36 = _scope130;
			NameScope nameScope37 = _scope131;
			NameScope nameScope38 = _scope132;
			NameScope nameScope39 = _scope133;
			NameScope nameScope40 = _scope134;
			NameScope nameScope41 = _scope135;
			NameScope nameScope42 = _scope136;
			NameScope nameScope43 = _scope137;
			NameScope nameScope44 = _scope138;
			NameScope nameScope45 = _scope139;
			NameScope nameScope46 = _scope140;
			NameScope nameScope47 = _scope141;
			NameScope nameScope48 = _scope142;
			NameScope nameScope49 = _scope143;
			NameScope nameScope50 = _scope144;
			NameScope nameScope51 = _scope145;
			NameScope nameScope52 = _scope146;
			NameScope nameScope53 = _scope147;
			NameScope nameScope54 = _scope148;
			NameScope nameScope55 = _scope149;
			NameScope nameScope56 = _scope150;
			NameScope nameScope57 = _scope151;
			NameScope nameScope58 = _scope152;
			NameScope nameScope59 = _scope153;
			NameScope nameScope60 = _scope154;
			NameScope nameScope61 = _scope155;
			NameScope nameScope62 = _scope156;
			NameScope nameScope63 = _scope157;
			NameScope nameScope64 = _scope158;
			NameScope nameScope65 = _scope159;
			NameScope nameScope66 = _scope160;
			NameScope nameScope67 = _scope161;
			NameScope nameScope68 = _scope162;
			NameScope nameScope69 = _scope163;
			NameScope nameScope70 = _scope164;
			NameScope nameScope71 = _scope165;
			NameScope nameScope72 = _scope166;
			NameScope nameScope73 = _scope167;
			NameScope nameScope74 = _scope168;
			NameScope nameScope75 = _scope169;
			NameScope nameScope76 = _scope170;
			NameScope nameScope77 = _scope171;
			NameScope nameScope78 = _scope172;
			NameScope nameScope79 = _scope173;
			NameScope nameScope80 = _scope174;
			NameScope nameScope81 = _scope175;
			NameScope nameScope82 = _scope176;
			NameScope nameScope83 = _scope177;
			NameScope nameScope84 = _scope178;
			NameScope nameScope85 = _scope179;
			NameScope nameScope86 = _scope180;
			NameScope nameScope87 = _scope181;
			NameScope nameScope88 = _scope182;
			NameScope nameScope89 = _scope183;
			NameScope nameScope90 = _scope184;
			NameScope nameScope91 = _scope185;
			NameScope nameScope92 = _scope186;
			NameScope nameScope93 = _scope187;
			NameScope nameScope94 = _scope188;
			NameScope nameScope95 = _scope189;
			NameScope nameScope96 = _scope190;
			NameScope nameScope97 = _scope191;
			DynamicResourceExtension dynamicResourceExtension12 = new DynamicResourceExtension();
			BindingExtension bindingExtension5 = new BindingExtension();
			DynamicResourceExtension dynamicResourceExtension13 = new DynamicResourceExtension();
			Label label3 = new Label();
			StackLayout stackLayout3 = new StackLayout();
			ViewCell viewCell = new ViewCell();
			NameScope value3 = new NameScope();
			NameScope.SetNameScope(viewCell, value3);
			stackLayout3.transientNamescope = value3;
			label3.transientNamescope = value3;
			viewCell.Height = 20.0;
			dynamicResourceExtension12.Key = "BgFrameContent";
			XamlServiceProvider xamlServiceProvider16 = new XamlServiceProvider();
			xamlServiceProvider16.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(111, 37)));
			DynamicResource dynamicResource12 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension12).ProvideValue((IServiceProvider)xamlServiceProvider16);
			((IDynamicResourceHandler)stackLayout3).SetDynamicResource(VisualElement.BackgroundProperty, dynamicResource12.Key);
			bindingExtension5.Path = "Date";
			XamlServiceProvider xamlServiceProvider17 = new XamlServiceProvider();
			Type? typeFromHandle5 = typeof(IXamlTypeResolver);
			XmlNamespaceResolver xmlNamespaceResolver5 = new XmlNamespaceResolver();
			xmlNamespaceResolver5.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
			xmlNamespaceResolver5.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
			xmlNamespaceResolver5.Add("vm", "clr-namespace:Colibri.App.ViewModels.Home");
			xmlNamespaceResolver5.Add("local", "clr-namespace:Colibri.App.Features");
			xmlNamespaceResolver5.Add("icons", "clr-namespace:Colibri.App.Models");
			xmlNamespaceResolver5.Add("lblControls", "clr-namespace:Colibri.App.Controls.Label");
			xmlNamespaceResolver5.Add("controls", "clr-namespace:Colibri.App.Controls");
			xmlNamespaceResolver5.Add("toolkit", "http://schemas.microsoft.com/dotnet/2022/maui/toolkit");
			xamlServiceProvider17.Add(typeFromHandle5, new XamlTypeResolver(xmlNamespaceResolver5, typeof(_003CInitializeComponent_003E_anonXamlCDataTemplate_5).Assembly));
			BindingBase binding5 = ((IMarkupExtension<BindingBase>)bindingExtension5).ProvideValue((IServiceProvider)xamlServiceProvider17);
			label3.SetBinding(Label.TextProperty, binding5);
			dynamicResourceExtension13.Key = "Default80";
			XamlServiceProvider xamlServiceProvider18 = new XamlServiceProvider();
			xamlServiceProvider18.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(114, 41)));
			DynamicResource dynamicResource13 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension13).ProvideValue((IServiceProvider)xamlServiceProvider18);
			((IDynamicResourceHandler)label3).SetDynamicResource(Label.TextColorProperty, dynamicResource13.Key);
			label3.SetValue(Label.FontSizeProperty, 14.0);
			label3.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
			label3.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Start);
			label3.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
			stackLayout3.Children.Add(label3);
			viewCell.View = stackLayout3;
			return viewCell;
		};
		listView.SetValue(ListView.GroupHeaderTemplateProperty, dataTemplate2);
		NameScope _scope192 = nameScope;
		NameScope _scope193 = nameScope;
		NameScope _scope194 = nameScope;
		NameScope _scope195 = nameScope;
		NameScope _scope196 = nameScope;
		NameScope _scope197 = nameScope;
		NameScope _scope198 = nameScope;
		NameScope _scope199 = nameScope;
		NameScope _scope200 = nameScope;
		NameScope _scope201 = nameScope;
		NameScope _scope202 = nameScope;
		NameScope _scope203 = nameScope;
		NameScope _scope204 = nameScope;
		NameScope _scope205 = nameScope;
		NameScope _scope206 = nameScope;
		NameScope _scope207 = nameScope;
		NameScope _scope208 = nameScope;
		NameScope _scope209 = nameScope;
		NameScope _scope210 = nameScope;
		NameScope _scope211 = nameScope;
		NameScope _scope212 = nameScope;
		NameScope _scope213 = nameScope;
		NameScope _scope214 = nameScope;
		NameScope _scope215 = nameScope;
		NameScope _scope216 = nameScope;
		NameScope _scope217 = nameScope;
		NameScope _scope218 = nameScope;
		NameScope _scope219 = nameScope;
		NameScope _scope220 = nameScope;
		NameScope _scope221 = nameScope;
		NameScope _scope222 = nameScope;
		NameScope _scope223 = nameScope;
		NameScope _scope224 = nameScope;
		NameScope _scope225 = nameScope;
		NameScope _scope226 = nameScope;
		NameScope _scope227 = nameScope;
		NameScope _scope228 = nameScope;
		NameScope _scope229 = nameScope;
		NameScope _scope230 = nameScope;
		NameScope _scope231 = nameScope;
		NameScope _scope232 = nameScope;
		NameScope _scope233 = nameScope;
		NameScope _scope234 = nameScope;
		NameScope _scope235 = nameScope;
		NameScope _scope236 = nameScope;
		NameScope _scope237 = nameScope;
		NameScope _scope238 = nameScope;
		NameScope _scope239 = nameScope;
		NameScope _scope240 = nameScope;
		NameScope _scope241 = nameScope;
		NameScope _scope242 = nameScope;
		NameScope _scope243 = nameScope;
		NameScope _scope244 = nameScope;
		NameScope _scope245 = nameScope;
		NameScope _scope246 = nameScope;
		NameScope _scope247 = nameScope;
		NameScope _scope248 = nameScope;
		NameScope _scope249 = nameScope;
		NameScope _scope250 = nameScope;
		NameScope _scope251 = nameScope;
		NameScope _scope252 = nameScope;
		NameScope _scope253 = nameScope;
		NameScope _scope254 = nameScope;
		NameScope _scope255 = nameScope;
		NameScope _scope256 = nameScope;
		NameScope _scope257 = nameScope;
		NameScope _scope258 = nameScope;
		NameScope _scope259 = nameScope;
		NameScope _scope260 = nameScope;
		NameScope _scope261 = nameScope;
		NameScope _scope262 = nameScope;
		NameScope _scope263 = nameScope;
		NameScope _scope264 = nameScope;
		NameScope _scope265 = nameScope;
		NameScope _scope266 = nameScope;
		NameScope _scope267 = nameScope;
		NameScope _scope268 = nameScope;
		NameScope _scope269 = nameScope;
		NameScope _scope270 = nameScope;
		NameScope _scope271 = nameScope;
		NameScope _scope272 = nameScope;
		NameScope _scope273 = nameScope;
		NameScope _scope274 = nameScope;
		NameScope _scope275 = nameScope;
		NameScope _scope276 = nameScope;
		NameScope _scope277 = nameScope;
		NameScope _scope278 = nameScope;
		NameScope _scope279 = nameScope;
		NameScope _scope280 = nameScope;
		NameScope _scope281 = nameScope;
		NameScope _scope282 = nameScope;
		NameScope _scope283 = nameScope;
		NameScope _scope284 = nameScope;
		NameScope _scope285 = nameScope;
		NameScope _scope286 = nameScope;
		NameScope _scope287 = nameScope;
		object[] array3 = new object[0 + 6];
		array3[0] = dataTemplate3;
		array3[1] = listView;
		array3[2] = stackLayout;
		array3[3] = grid3;
		array3[4] = grid4;
		array3[5] = movementsPage;
		object[] parentValues3 = array3;
		MovementsPage root3 = movementsPage;
		dataTemplate3.LoadTemplate = () =>
		{
			NameScope nameScope2 = _scope192;
			NameScope nameScope3 = _scope193;
			NameScope nameScope4 = _scope194;
			NameScope nameScope5 = _scope195;
			NameScope nameScope6 = _scope196;
			NameScope nameScope7 = _scope197;
			NameScope nameScope8 = _scope198;
			NameScope nameScope9 = _scope199;
			NameScope nameScope10 = _scope200;
			NameScope nameScope11 = _scope201;
			NameScope nameScope12 = _scope202;
			NameScope nameScope13 = _scope203;
			NameScope nameScope14 = _scope204;
			NameScope nameScope15 = _scope205;
			NameScope nameScope16 = _scope206;
			NameScope nameScope17 = _scope207;
			NameScope nameScope18 = _scope208;
			NameScope nameScope19 = _scope209;
			NameScope nameScope20 = _scope210;
			NameScope nameScope21 = _scope211;
			NameScope nameScope22 = _scope212;
			NameScope nameScope23 = _scope213;
			NameScope nameScope24 = _scope214;
			NameScope nameScope25 = _scope215;
			NameScope nameScope26 = _scope216;
			NameScope nameScope27 = _scope217;
			NameScope nameScope28 = _scope218;
			NameScope nameScope29 = _scope219;
			NameScope nameScope30 = _scope220;
			NameScope nameScope31 = _scope221;
			NameScope nameScope32 = _scope222;
			NameScope nameScope33 = _scope223;
			NameScope nameScope34 = _scope224;
			NameScope nameScope35 = _scope225;
			NameScope nameScope36 = _scope226;
			NameScope nameScope37 = _scope227;
			NameScope nameScope38 = _scope228;
			NameScope nameScope39 = _scope229;
			NameScope nameScope40 = _scope230;
			NameScope nameScope41 = _scope231;
			NameScope nameScope42 = _scope232;
			NameScope nameScope43 = _scope233;
			NameScope nameScope44 = _scope234;
			NameScope nameScope45 = _scope235;
			NameScope nameScope46 = _scope236;
			NameScope nameScope47 = _scope237;
			NameScope nameScope48 = _scope238;
			NameScope nameScope49 = _scope239;
			NameScope nameScope50 = _scope240;
			NameScope nameScope51 = _scope241;
			NameScope nameScope52 = _scope242;
			NameScope nameScope53 = _scope243;
			NameScope nameScope54 = _scope244;
			NameScope nameScope55 = _scope245;
			NameScope nameScope56 = _scope246;
			NameScope nameScope57 = _scope247;
			NameScope nameScope58 = _scope248;
			NameScope nameScope59 = _scope249;
			NameScope nameScope60 = _scope250;
			NameScope nameScope61 = _scope251;
			NameScope nameScope62 = _scope252;
			NameScope nameScope63 = _scope253;
			NameScope nameScope64 = _scope254;
			NameScope nameScope65 = _scope255;
			NameScope nameScope66 = _scope256;
			NameScope nameScope67 = _scope257;
			NameScope nameScope68 = _scope258;
			NameScope nameScope69 = _scope259;
			NameScope nameScope70 = _scope260;
			NameScope nameScope71 = _scope261;
			NameScope nameScope72 = _scope262;
			NameScope nameScope73 = _scope263;
			NameScope nameScope74 = _scope264;
			NameScope nameScope75 = _scope265;
			NameScope nameScope76 = _scope266;
			NameScope nameScope77 = _scope267;
			NameScope nameScope78 = _scope268;
			NameScope nameScope79 = _scope269;
			NameScope nameScope80 = _scope270;
			NameScope nameScope81 = _scope271;
			NameScope nameScope82 = _scope272;
			NameScope nameScope83 = _scope273;
			NameScope nameScope84 = _scope274;
			NameScope nameScope85 = _scope275;
			NameScope nameScope86 = _scope276;
			NameScope nameScope87 = _scope277;
			NameScope nameScope88 = _scope278;
			NameScope nameScope89 = _scope279;
			NameScope nameScope90 = _scope280;
			NameScope nameScope91 = _scope281;
			NameScope nameScope92 = _scope282;
			NameScope nameScope93 = _scope283;
			NameScope nameScope94 = _scope284;
			NameScope nameScope95 = _scope285;
			NameScope nameScope96 = _scope286;
			NameScope nameScope97 = _scope287;
			DynamicResourceExtension dynamicResourceExtension12 = new DynamicResourceExtension();
			RowDefinition rowDefinition = new RowDefinition();
			RowDefinition rowDefinition2 = new RowDefinition();
			RowDefinition rowDefinition3 = new RowDefinition();
			ColumnDefinition columnDefinition = new ColumnDefinition();
			ColumnDefinition columnDefinition2 = new ColumnDefinition();
			BindingExtension bindingExtension5 = new BindingExtension();
			BindingExtension bindingExtension6 = new BindingExtension();
			TapGestureRecognizer tapGestureRecognizer2 = new TapGestureRecognizer();
			BindingExtension bindingExtension7 = new BindingExtension();
			DynamicResourceExtension dynamicResourceExtension13 = new DynamicResourceExtension();
			BindingExtension bindingExtension8 = new BindingExtension();
			Setter setter = new Setter();
			DataTrigger dataTrigger = new DataTrigger(typeof(Label));
			Label label3 = new Label();
			BindingExtension bindingExtension9 = new BindingExtension();
			DynamicResourceExtension dynamicResourceExtension14 = new DynamicResourceExtension();
			BindingExtension bindingExtension10 = new BindingExtension();
			Setter setter2 = new Setter();
			DataTrigger dataTrigger2 = new DataTrigger(typeof(Label));
			Label label4 = new Label();
			BindingExtension bindingExtension11 = new BindingExtension();
			BindingExtension bindingExtension12 = new BindingExtension();
			BindingExtension bindingExtension13 = new BindingExtension();
			BindingExtension bindingExtension14 = new BindingExtension();
			BindingExtension bindingExtension15 = new BindingExtension();
			BalanceLabel balanceLabel = new BalanceLabel();
			DynamicResourceExtension dynamicResourceExtension15 = new DynamicResourceExtension();
			BoxView boxView = new BoxView();
			Grid grid5 = new Grid();
			ViewCell viewCell = new ViewCell();
			NameScope value3 = new NameScope();
			NameScope.SetNameScope(viewCell, value3);
			grid5.transientNamescope = value3;
			tapGestureRecognizer2.transientNamescope = value3;
			label3.transientNamescope = value3;
			label4.transientNamescope = value3;
			balanceLabel.transientNamescope = value3;
			boxView.transientNamescope = value3;
			grid5.SetValue(Microsoft.Maui.Controls.Layout.PaddingProperty, new Thickness(10.0, 10.0, 0.0, 0.0));
			dynamicResourceExtension12.Key = "BgFrameContent";
			XamlServiceProvider xamlServiceProvider16 = new XamlServiceProvider();
			xamlServiceProvider16.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(129, 37)));
			DynamicResource dynamicResource12 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension12).ProvideValue((IServiceProvider)xamlServiceProvider16);
			((IDynamicResourceHandler)grid5).SetDynamicResource(VisualElement.BackgroundProperty, dynamicResource12.Key);
			rowDefinition.SetValue(RowDefinition.HeightProperty, GridLength.Auto);
			((DefinitionCollection<RowDefinition>)grid5.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition);
			rowDefinition2.SetValue(RowDefinition.HeightProperty, GridLength.Auto);
			((DefinitionCollection<RowDefinition>)grid5.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition2);
			rowDefinition3.SetValue(RowDefinition.HeightProperty, GridLength.Auto);
			((DefinitionCollection<RowDefinition>)grid5.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition3);
			columnDefinition.SetValue(ColumnDefinition.WidthProperty, GridLength.Star);
			((DefinitionCollection<ColumnDefinition>)grid5.GetValue(Grid.ColumnDefinitionsProperty)).Add(columnDefinition);
			columnDefinition2.SetValue(ColumnDefinition.WidthProperty, GridLength.Auto);
			((DefinitionCollection<ColumnDefinition>)grid5.GetValue(Grid.ColumnDefinitionsProperty)).Add(columnDefinition2);
			bindingExtension5.Path = "SelectedMovementCommand";
			XamlServiceProvider xamlServiceProvider17 = new XamlServiceProvider();
			Type? typeFromHandle5 = typeof(IXamlTypeResolver);
			XmlNamespaceResolver xmlNamespaceResolver5 = new XmlNamespaceResolver();
			xmlNamespaceResolver5.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
			xmlNamespaceResolver5.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
			xmlNamespaceResolver5.Add("vm", "clr-namespace:Colibri.App.ViewModels.Home");
			xmlNamespaceResolver5.Add("local", "clr-namespace:Colibri.App.Features");
			xmlNamespaceResolver5.Add("icons", "clr-namespace:Colibri.App.Models");
			xmlNamespaceResolver5.Add("lblControls", "clr-namespace:Colibri.App.Controls.Label");
			xmlNamespaceResolver5.Add("controls", "clr-namespace:Colibri.App.Controls");
			xmlNamespaceResolver5.Add("toolkit", "http://schemas.microsoft.com/dotnet/2022/maui/toolkit");
			xamlServiceProvider17.Add(typeFromHandle5, new XamlTypeResolver(xmlNamespaceResolver5, typeof(_003CInitializeComponent_003E_anonXamlCDataTemplate_6).Assembly));
			BindingBase binding5 = ((IMarkupExtension<BindingBase>)bindingExtension5).ProvideValue((IServiceProvider)xamlServiceProvider17);
			tapGestureRecognizer2.SetBinding(TapGestureRecognizer.CommandProperty, binding5);
			bindingExtension6.Path = ".";
			XamlServiceProvider xamlServiceProvider18 = new XamlServiceProvider();
			Type? typeFromHandle6 = typeof(IXamlTypeResolver);
			XmlNamespaceResolver xmlNamespaceResolver6 = new XmlNamespaceResolver();
			xmlNamespaceResolver6.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
			xmlNamespaceResolver6.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
			xmlNamespaceResolver6.Add("vm", "clr-namespace:Colibri.App.ViewModels.Home");
			xmlNamespaceResolver6.Add("local", "clr-namespace:Colibri.App.Features");
			xmlNamespaceResolver6.Add("icons", "clr-namespace:Colibri.App.Models");
			xmlNamespaceResolver6.Add("lblControls", "clr-namespace:Colibri.App.Controls.Label");
			xmlNamespaceResolver6.Add("controls", "clr-namespace:Colibri.App.Controls");
			xmlNamespaceResolver6.Add("toolkit", "http://schemas.microsoft.com/dotnet/2022/maui/toolkit");
			xamlServiceProvider18.Add(typeFromHandle6, new XamlTypeResolver(xmlNamespaceResolver6, typeof(_003CInitializeComponent_003E_anonXamlCDataTemplate_6).Assembly));
			BindingBase binding6 = ((IMarkupExtension<BindingBase>)bindingExtension6).ProvideValue((IServiceProvider)xamlServiceProvider18);
			tapGestureRecognizer2.SetBinding(TapGestureRecognizer.CommandParameterProperty, binding6);
			grid5.GestureRecognizers.Add(tapGestureRecognizer2);
			label3.SetValue(Grid.RowProperty, 0);
			label3.SetValue(Grid.ColumnProperty, 0);
			label3.SetValue(View.MarginProperty, new Thickness(0.0));
			bindingExtension7.Path = "Title";
			XamlServiceProvider xamlServiceProvider19 = new XamlServiceProvider();
			Type? typeFromHandle7 = typeof(IXamlTypeResolver);
			XmlNamespaceResolver xmlNamespaceResolver7 = new XmlNamespaceResolver();
			xmlNamespaceResolver7.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
			xmlNamespaceResolver7.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
			xmlNamespaceResolver7.Add("vm", "clr-namespace:Colibri.App.ViewModels.Home");
			xmlNamespaceResolver7.Add("local", "clr-namespace:Colibri.App.Features");
			xmlNamespaceResolver7.Add("icons", "clr-namespace:Colibri.App.Models");
			xmlNamespaceResolver7.Add("lblControls", "clr-namespace:Colibri.App.Controls.Label");
			xmlNamespaceResolver7.Add("controls", "clr-namespace:Colibri.App.Controls");
			xmlNamespaceResolver7.Add("toolkit", "http://schemas.microsoft.com/dotnet/2022/maui/toolkit");
			xamlServiceProvider19.Add(typeFromHandle7, new XamlTypeResolver(xmlNamespaceResolver7, typeof(_003CInitializeComponent_003E_anonXamlCDataTemplate_6).Assembly));
			BindingBase binding7 = ((IMarkupExtension<BindingBase>)bindingExtension7).ProvideValue((IServiceProvider)xamlServiceProvider19);
			label3.SetBinding(Label.TextProperty, binding7);
			dynamicResourceExtension13.Key = "Default80";
			XamlServiceProvider xamlServiceProvider20 = new XamlServiceProvider();
			xamlServiceProvider20.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(145, 41)));
			DynamicResource dynamicResource13 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension13).ProvideValue((IServiceProvider)xamlServiceProvider20);
			((IDynamicResourceHandler)label3).SetDynamicResource(Label.TextColorProperty, dynamicResource13.Key);
			label3.SetValue(Label.FontSizeProperty, 14.0);
			label3.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
			label3.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Start);
			label3.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
			bindingExtension8.Path = "IsItalic";
			XamlServiceProvider xamlServiceProvider21 = new XamlServiceProvider();
			Type? typeFromHandle8 = typeof(IXamlTypeResolver);
			XmlNamespaceResolver xmlNamespaceResolver8 = new XmlNamespaceResolver();
			xmlNamespaceResolver8.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
			xmlNamespaceResolver8.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
			xmlNamespaceResolver8.Add("vm", "clr-namespace:Colibri.App.ViewModels.Home");
			xmlNamespaceResolver8.Add("local", "clr-namespace:Colibri.App.Features");
			xmlNamespaceResolver8.Add("icons", "clr-namespace:Colibri.App.Models");
			xmlNamespaceResolver8.Add("lblControls", "clr-namespace:Colibri.App.Controls.Label");
			xmlNamespaceResolver8.Add("controls", "clr-namespace:Colibri.App.Controls");
			xmlNamespaceResolver8.Add("toolkit", "http://schemas.microsoft.com/dotnet/2022/maui/toolkit");
			xamlServiceProvider21.Add(typeFromHandle8, new XamlTypeResolver(xmlNamespaceResolver8, typeof(_003CInitializeComponent_003E_anonXamlCDataTemplate_6).Assembly));
			BindingBase binding8 = ((IMarkupExtension<BindingBase>)bindingExtension8).ProvideValue((IServiceProvider)xamlServiceProvider21);
			dataTrigger.Binding = binding8;
			dataTrigger.Value = "True";
			setter.Property = Label.FontAttributesProperty;
			setter.Value = "Italic";
			setter.Value = FontAttributes.Italic;
			dataTrigger.Setters.Add(setter);
			((ICollection<TriggerBase>)label3.GetValue(VisualElement.TriggersProperty)).Add((TriggerBase)dataTrigger);
			grid5.Children.Add(label3);
			label4.SetValue(Grid.RowProperty, 1);
			label4.SetValue(Grid.ColumnProperty, 0);
			label4.SetValue(View.MarginProperty, new Thickness(0.0, 0.0, 0.0, 5.0));
			bindingExtension9.Path = "Description";
			XamlServiceProvider xamlServiceProvider22 = new XamlServiceProvider();
			Type? typeFromHandle9 = typeof(IXamlTypeResolver);
			XmlNamespaceResolver xmlNamespaceResolver9 = new XmlNamespaceResolver();
			xmlNamespaceResolver9.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
			xmlNamespaceResolver9.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
			xmlNamespaceResolver9.Add("vm", "clr-namespace:Colibri.App.ViewModels.Home");
			xmlNamespaceResolver9.Add("local", "clr-namespace:Colibri.App.Features");
			xmlNamespaceResolver9.Add("icons", "clr-namespace:Colibri.App.Models");
			xmlNamespaceResolver9.Add("lblControls", "clr-namespace:Colibri.App.Controls.Label");
			xmlNamespaceResolver9.Add("controls", "clr-namespace:Colibri.App.Controls");
			xmlNamespaceResolver9.Add("toolkit", "http://schemas.microsoft.com/dotnet/2022/maui/toolkit");
			xamlServiceProvider22.Add(typeFromHandle9, new XamlTypeResolver(xmlNamespaceResolver9, typeof(_003CInitializeComponent_003E_anonXamlCDataTemplate_6).Assembly));
			BindingBase binding9 = ((IMarkupExtension<BindingBase>)bindingExtension9).ProvideValue((IServiceProvider)xamlServiceProvider22);
			label4.SetBinding(Label.TextProperty, binding9);
			dynamicResourceExtension14.Key = "Default80";
			XamlServiceProvider xamlServiceProvider23 = new XamlServiceProvider();
			xamlServiceProvider23.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(162, 41)));
			DynamicResource dynamicResource14 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension14).ProvideValue((IServiceProvider)xamlServiceProvider23);
			((IDynamicResourceHandler)label4).SetDynamicResource(Label.TextColorProperty, dynamicResource14.Key);
			label4.SetValue(Label.FontSizeProperty, 12.0);
			label4.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
			label4.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Start);
			label4.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
			label4.SetValue(Label.LineBreakModeProperty, LineBreakMode.TailTruncation);
			bindingExtension10.Path = "IsItalic";
			XamlServiceProvider xamlServiceProvider24 = new XamlServiceProvider();
			Type? typeFromHandle10 = typeof(IXamlTypeResolver);
			XmlNamespaceResolver xmlNamespaceResolver10 = new XmlNamespaceResolver();
			xmlNamespaceResolver10.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
			xmlNamespaceResolver10.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
			xmlNamespaceResolver10.Add("vm", "clr-namespace:Colibri.App.ViewModels.Home");
			xmlNamespaceResolver10.Add("local", "clr-namespace:Colibri.App.Features");
			xmlNamespaceResolver10.Add("icons", "clr-namespace:Colibri.App.Models");
			xmlNamespaceResolver10.Add("lblControls", "clr-namespace:Colibri.App.Controls.Label");
			xmlNamespaceResolver10.Add("controls", "clr-namespace:Colibri.App.Controls");
			xmlNamespaceResolver10.Add("toolkit", "http://schemas.microsoft.com/dotnet/2022/maui/toolkit");
			xamlServiceProvider24.Add(typeFromHandle10, new XamlTypeResolver(xmlNamespaceResolver10, typeof(_003CInitializeComponent_003E_anonXamlCDataTemplate_6).Assembly));
			BindingBase binding10 = ((IMarkupExtension<BindingBase>)bindingExtension10).ProvideValue((IServiceProvider)xamlServiceProvider24);
			dataTrigger2.Binding = binding10;
			dataTrigger2.Value = "True";
			setter2.Property = Label.FontAttributesProperty;
			setter2.Value = "Italic";
			setter2.Value = FontAttributes.Italic;
			dataTrigger2.Setters.Add(setter2);
			((ICollection<TriggerBase>)label4.GetValue(VisualElement.TriggersProperty)).Add((TriggerBase)dataTrigger2);
			grid5.Children.Add(label4);
			balanceLabel.SetValue(Grid.RowProperty, 0);
			balanceLabel.SetValue(Grid.RowSpanProperty, 2);
			balanceLabel.SetValue(Grid.ColumnProperty, 1);
			balanceLabel.SetValue(View.MarginProperty, new Thickness(0.0));
			bindingExtension11.Path = "Balance";
			XamlServiceProvider xamlServiceProvider25 = new XamlServiceProvider();
			Type? typeFromHandle11 = typeof(IXamlTypeResolver);
			XmlNamespaceResolver xmlNamespaceResolver11 = new XmlNamespaceResolver();
			xmlNamespaceResolver11.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
			xmlNamespaceResolver11.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
			xmlNamespaceResolver11.Add("vm", "clr-namespace:Colibri.App.ViewModels.Home");
			xmlNamespaceResolver11.Add("local", "clr-namespace:Colibri.App.Features");
			xmlNamespaceResolver11.Add("icons", "clr-namespace:Colibri.App.Models");
			xmlNamespaceResolver11.Add("lblControls", "clr-namespace:Colibri.App.Controls.Label");
			xmlNamespaceResolver11.Add("controls", "clr-namespace:Colibri.App.Controls");
			xmlNamespaceResolver11.Add("toolkit", "http://schemas.microsoft.com/dotnet/2022/maui/toolkit");
			xamlServiceProvider25.Add(typeFromHandle11, new XamlTypeResolver(xmlNamespaceResolver11, typeof(_003CInitializeComponent_003E_anonXamlCDataTemplate_6).Assembly));
			BindingBase binding11 = ((IMarkupExtension<BindingBase>)bindingExtension11).ProvideValue((IServiceProvider)xamlServiceProvider25);
			balanceLabel.SetBinding(BalanceLabel.BalanceValueProperty, binding11);
			bindingExtension12.Path = "MovementType";
			XamlServiceProvider xamlServiceProvider26 = new XamlServiceProvider();
			Type? typeFromHandle12 = typeof(IXamlTypeResolver);
			XmlNamespaceResolver xmlNamespaceResolver12 = new XmlNamespaceResolver();
			xmlNamespaceResolver12.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
			xmlNamespaceResolver12.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
			xmlNamespaceResolver12.Add("vm", "clr-namespace:Colibri.App.ViewModels.Home");
			xmlNamespaceResolver12.Add("local", "clr-namespace:Colibri.App.Features");
			xmlNamespaceResolver12.Add("icons", "clr-namespace:Colibri.App.Models");
			xmlNamespaceResolver12.Add("lblControls", "clr-namespace:Colibri.App.Controls.Label");
			xmlNamespaceResolver12.Add("controls", "clr-namespace:Colibri.App.Controls");
			xmlNamespaceResolver12.Add("toolkit", "http://schemas.microsoft.com/dotnet/2022/maui/toolkit");
			xamlServiceProvider26.Add(typeFromHandle12, new XamlTypeResolver(xmlNamespaceResolver12, typeof(_003CInitializeComponent_003E_anonXamlCDataTemplate_6).Assembly));
			BindingBase binding12 = ((IMarkupExtension<BindingBase>)bindingExtension12).ProvideValue((IServiceProvider)xamlServiceProvider26);
			balanceLabel.SetBinding(BalanceLabel.IsExitProperty, binding12);
			bindingExtension13.Path = "Status";
			XamlServiceProvider xamlServiceProvider27 = new XamlServiceProvider();
			Type? typeFromHandle13 = typeof(IXamlTypeResolver);
			XmlNamespaceResolver xmlNamespaceResolver13 = new XmlNamespaceResolver();
			xmlNamespaceResolver13.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
			xmlNamespaceResolver13.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
			xmlNamespaceResolver13.Add("vm", "clr-namespace:Colibri.App.ViewModels.Home");
			xmlNamespaceResolver13.Add("local", "clr-namespace:Colibri.App.Features");
			xmlNamespaceResolver13.Add("icons", "clr-namespace:Colibri.App.Models");
			xmlNamespaceResolver13.Add("lblControls", "clr-namespace:Colibri.App.Controls.Label");
			xmlNamespaceResolver13.Add("controls", "clr-namespace:Colibri.App.Controls");
			xmlNamespaceResolver13.Add("toolkit", "http://schemas.microsoft.com/dotnet/2022/maui/toolkit");
			xamlServiceProvider27.Add(typeFromHandle13, new XamlTypeResolver(xmlNamespaceResolver13, typeof(_003CInitializeComponent_003E_anonXamlCDataTemplate_6).Assembly));
			BindingBase binding13 = ((IMarkupExtension<BindingBase>)bindingExtension13).ProvideValue((IServiceProvider)xamlServiceProvider27);
			balanceLabel.SetBinding(BalanceLabel.StatusBalanceProperty, binding13);
			bindingExtension14.Path = "AllowsClarification";
			XamlServiceProvider xamlServiceProvider28 = new XamlServiceProvider();
			Type? typeFromHandle14 = typeof(IXamlTypeResolver);
			XmlNamespaceResolver xmlNamespaceResolver14 = new XmlNamespaceResolver();
			xmlNamespaceResolver14.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
			xmlNamespaceResolver14.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
			xmlNamespaceResolver14.Add("vm", "clr-namespace:Colibri.App.ViewModels.Home");
			xmlNamespaceResolver14.Add("local", "clr-namespace:Colibri.App.Features");
			xmlNamespaceResolver14.Add("icons", "clr-namespace:Colibri.App.Models");
			xmlNamespaceResolver14.Add("lblControls", "clr-namespace:Colibri.App.Controls.Label");
			xmlNamespaceResolver14.Add("controls", "clr-namespace:Colibri.App.Controls");
			xmlNamespaceResolver14.Add("toolkit", "http://schemas.microsoft.com/dotnet/2022/maui/toolkit");
			xamlServiceProvider28.Add(typeFromHandle14, new XamlTypeResolver(xmlNamespaceResolver14, typeof(_003CInitializeComponent_003E_anonXamlCDataTemplate_6).Assembly));
			BindingBase binding14 = ((IMarkupExtension<BindingBase>)bindingExtension14).ProvideValue((IServiceProvider)xamlServiceProvider28);
			balanceLabel.SetBinding(BalanceLabel.AllowsClarificationProperty, binding14);
			bindingExtension15.Path = "Currency";
			XamlServiceProvider xamlServiceProvider29 = new XamlServiceProvider();
			Type? typeFromHandle15 = typeof(IXamlTypeResolver);
			XmlNamespaceResolver xmlNamespaceResolver15 = new XmlNamespaceResolver();
			xmlNamespaceResolver15.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
			xmlNamespaceResolver15.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
			xmlNamespaceResolver15.Add("vm", "clr-namespace:Colibri.App.ViewModels.Home");
			xmlNamespaceResolver15.Add("local", "clr-namespace:Colibri.App.Features");
			xmlNamespaceResolver15.Add("icons", "clr-namespace:Colibri.App.Models");
			xmlNamespaceResolver15.Add("lblControls", "clr-namespace:Colibri.App.Controls.Label");
			xmlNamespaceResolver15.Add("controls", "clr-namespace:Colibri.App.Controls");
			xmlNamespaceResolver15.Add("toolkit", "http://schemas.microsoft.com/dotnet/2022/maui/toolkit");
			xamlServiceProvider29.Add(typeFromHandle15, new XamlTypeResolver(xmlNamespaceResolver15, typeof(_003CInitializeComponent_003E_anonXamlCDataTemplate_6).Assembly));
			BindingBase binding15 = ((IMarkupExtension<BindingBase>)bindingExtension15).ProvideValue((IServiceProvider)xamlServiceProvider29);
			balanceLabel.SetBinding(BalanceLabel.CurrencyProperty, binding15);
			balanceLabel.SetValue(View.HorizontalOptionsProperty, LayoutOptions.End);
			balanceLabel.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
			grid5.Children.Add(balanceLabel);
			boxView.SetValue(Grid.RowProperty, 3);
			boxView.SetValue(Grid.ColumnSpanProperty, 2);
			boxView.SetValue(View.MarginProperty, new Thickness(0.0, 5.0, 0.0, 5.0));
			dynamicResourceExtension15.Key = "LineStyle";
			XamlServiceProvider xamlServiceProvider30 = new XamlServiceProvider();
			xamlServiceProvider30.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(192, 41)));
			DynamicResource dynamicResource15 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension15).ProvideValue((IServiceProvider)xamlServiceProvider30);
			((IDynamicResourceHandler)boxView).SetDynamicResource(VisualElement.StyleProperty, dynamicResource15.Key);
			grid5.Children.Add(boxView);
			viewCell.View = grid5;
			return viewCell;
		};
		listView.SetValue(ItemsView<Cell>.ItemTemplateProperty, dataTemplate3);
		stackLayout.Children.Add(listView);
		grid3.Children.Add(stackLayout);
		stackLayout2.SetValue(Grid.RowProperty, 1);
		stackLayout2.SetValue(View.MarginProperty, new Thickness(0.0, 20.0));
		stackLayout2.SetValue(StackLayout.OrientationProperty, StackOrientation.Vertical);
		dynamicResourceExtension10.Key = "BNTPM";
		XamlServiceProvider xamlServiceProvider12 = new XamlServiceProvider();
		xamlServiceProvider12.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(211, 21)));
		DynamicResource dynamicResource10 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension10).ProvideValue((IServiceProvider)xamlServiceProvider12);
		((IDynamicResourceHandler)button).SetDynamicResource(Button.TextProperty, dynamicResource10.Key);
		bindingExtension3.Path = "MoreMovementsEnabled";
		XamlServiceProvider xamlServiceProvider13 = new XamlServiceProvider();
		Type? typeFromHandle3 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver3 = new XmlNamespaceResolver();
		xmlNamespaceResolver3.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver3.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xmlNamespaceResolver3.Add("vm", "clr-namespace:Colibri.App.ViewModels.Home");
		xmlNamespaceResolver3.Add("local", "clr-namespace:Colibri.App.Features");
		xmlNamespaceResolver3.Add("icons", "clr-namespace:Colibri.App.Models");
		xmlNamespaceResolver3.Add("lblControls", "clr-namespace:Colibri.App.Controls.Label");
		xmlNamespaceResolver3.Add("controls", "clr-namespace:Colibri.App.Controls");
		xmlNamespaceResolver3.Add("toolkit", "http://schemas.microsoft.com/dotnet/2022/maui/toolkit");
		xamlServiceProvider13.Add(typeFromHandle3, new XamlTypeResolver(xmlNamespaceResolver3, typeof(MovementsPage).Assembly));
		BindingBase binding3 = ((IMarkupExtension<BindingBase>)bindingExtension3).ProvideValue((IServiceProvider)xamlServiceProvider13);
		button.SetBinding(VisualElement.IsEnabledProperty, binding3);
		bindingExtension4.Path = "MoreMovementsCommand";
		XamlServiceProvider xamlServiceProvider14 = new XamlServiceProvider();
		Type? typeFromHandle4 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver4 = new XmlNamespaceResolver();
		xmlNamespaceResolver4.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver4.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xmlNamespaceResolver4.Add("vm", "clr-namespace:Colibri.App.ViewModels.Home");
		xmlNamespaceResolver4.Add("local", "clr-namespace:Colibri.App.Features");
		xmlNamespaceResolver4.Add("icons", "clr-namespace:Colibri.App.Models");
		xmlNamespaceResolver4.Add("lblControls", "clr-namespace:Colibri.App.Controls.Label");
		xmlNamespaceResolver4.Add("controls", "clr-namespace:Colibri.App.Controls");
		xmlNamespaceResolver4.Add("toolkit", "http://schemas.microsoft.com/dotnet/2022/maui/toolkit");
		xamlServiceProvider14.Add(typeFromHandle4, new XamlTypeResolver(xmlNamespaceResolver4, typeof(MovementsPage).Assembly));
		BindingBase binding4 = ((IMarkupExtension<BindingBase>)bindingExtension4).ProvideValue((IServiceProvider)xamlServiceProvider14);
		button.SetBinding(Button.CommandProperty, binding4);
		dynamicResourceExtension11.Key = "PrimaryButtonStyle";
		XamlServiceProvider xamlServiceProvider15 = new XamlServiceProvider();
		xamlServiceProvider15.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(214, 21)));
		DynamicResource dynamicResource11 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension11).ProvideValue((IServiceProvider)xamlServiceProvider15);
		((IDynamicResourceHandler)button).SetDynamicResource(VisualElement.StyleProperty, dynamicResource11.Key);
		button.SetValue(Element.AutomationIdProperty, "BtmSeeMore-Movements");
		stackLayout2.Children.Add(button);
		grid3.Children.Add(stackLayout2);
		grid4.Children.Add(grid3);
		movementsPage.SetValue(ContentPage.ContentProperty, grid4);
	}
}
