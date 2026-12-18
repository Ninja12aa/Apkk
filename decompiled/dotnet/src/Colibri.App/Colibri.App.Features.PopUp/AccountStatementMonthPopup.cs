using System;
using System.CodeDom.Compiler;
using System.Collections.ObjectModel;
using System.Diagnostics.CodeAnalysis;
using System.Runtime.CompilerServices;
using Colibri.App.Models.Popups;
using Colibri.App.ViewModels.Popups;
using CommunityToolkit.Maui.Views;
using CommunityToolkit.Mvvm.Input;
using Microsoft.Maui;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Controls.Internals;
using Microsoft.Maui.Controls.Shapes;
using Microsoft.Maui.Controls.Xaml;
using Microsoft.Maui.Controls.Xaml.Internals;

namespace Colibri.App.Features.PopUp;

[XamlFilePath("Features/PopUp/AccountStatementMonthPopup.xaml")]
public class AccountStatementMonthPopup : Popup<AccountStatementMonthOption>
{
	[CompilerGenerated]
	private sealed class _003CInitializeComponent_003E_anonXamlCDataTemplate_16
	{
		internal object[] parentValues;

		internal AccountStatementMonthPopup root;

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
			Type typeFromHandle = typeof(AccountStatementMonthPopupViewModel);
			RelativeSourceExtension relativeSourceExtension = new RelativeSourceExtension();
			BindingExtension bindingExtension = new BindingExtension();
			BindingExtension bindingExtension2 = new BindingExtension();
			TapGestureRecognizer tapGestureRecognizer = new TapGestureRecognizer();
			BindingExtension bindingExtension3 = new BindingExtension();
			DynamicResourceExtension dynamicResourceExtension = new DynamicResourceExtension();
			Label label = new Label();
			BindingExtension bindingExtension4 = new BindingExtension();
			DynamicResourceExtension dynamicResourceExtension2 = new DynamicResourceExtension();
			RadioButton radioButton = new RadioButton();
			Grid grid = new Grid();
			NameScope nameScope76 = new NameScope();
			NameScope.SetNameScope(grid, nameScope76);
			tapGestureRecognizer.transientNamescope = nameScope76;
			label.transientNamescope = nameScope76;
			radioButton.transientNamescope = nameScope76;
			grid.SetValue(Microsoft.Maui.Controls.Layout.PaddingProperty, new Thickness(10.0, 10.0));
			grid.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Star), new ColumnDefinition(GridLength.Auto)));
			relativeSourceExtension.AncestorType = typeFromHandle;
			RelativeBindingSource source = ((IMarkupExtension<RelativeBindingSource>)relativeSourceExtension).ProvideValue((IServiceProvider)null);
			bindingExtension.Source = source;
			bindingExtension.Path = "SelectOptionCommand";
			XamlServiceProvider xamlServiceProvider = new XamlServiceProvider();
			Type? typeFromHandle2 = typeof(IXamlTypeResolver);
			XmlNamespaceResolver xmlNamespaceResolver = new XmlNamespaceResolver();
			xmlNamespaceResolver.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
			xmlNamespaceResolver.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
			xmlNamespaceResolver.Add("toolkit", "http://schemas.microsoft.com/dotnet/2022/maui/toolkit");
			xmlNamespaceResolver.Add("models", "clr-namespace:Colibri.App.Models.Popups");
			xmlNamespaceResolver.Add("vm", "clr-namespace:Colibri.App.ViewModels.Popups");
			xmlNamespaceResolver.Add("icons", "clr-namespace:Colibri.App.Models");
			xamlServiceProvider.Add(typeFromHandle2, new XamlTypeResolver(xmlNamespaceResolver, typeof(_003CInitializeComponent_003E_anonXamlCDataTemplate_16).Assembly));
			BindingBase binding = ((IMarkupExtension<BindingBase>)bindingExtension).ProvideValue((IServiceProvider)xamlServiceProvider);
			tapGestureRecognizer.SetBinding(TapGestureRecognizer.CommandProperty, binding);
			bindingExtension2.Path = ".";
			bindingExtension2.TypedBinding = new TypedBinding<AccountStatementMonthOption, AccountStatementMonthOption>((AccountStatementMonthOption P_0) => (P_0, true), null, null);
			bindingExtension2.TypedBinding.Mode = bindingExtension2.Mode;
			bindingExtension2.TypedBinding.Converter = bindingExtension2.Converter;
			bindingExtension2.TypedBinding.ConverterParameter = bindingExtension2.ConverterParameter;
			bindingExtension2.TypedBinding.StringFormat = bindingExtension2.StringFormat;
			bindingExtension2.TypedBinding.Source = bindingExtension2.Source;
			bindingExtension2.TypedBinding.UpdateSourceEventName = bindingExtension2.UpdateSourceEventName;
			bindingExtension2.TypedBinding.FallbackValue = bindingExtension2.FallbackValue;
			bindingExtension2.TypedBinding.TargetNullValue = bindingExtension2.TargetNullValue;
			BindingBase typedBinding = bindingExtension2.TypedBinding;
			tapGestureRecognizer.SetBinding(TapGestureRecognizer.CommandParameterProperty, typedBinding);
			grid.GestureRecognizers.Add(tapGestureRecognizer);
			label.SetValue(Grid.ColumnProperty, 0);
			bindingExtension3.Path = "DisplayText";
			bindingExtension3.TypedBinding = new TypedBinding<AccountStatementMonthOption, string>((AccountStatementMonthOption P_0) => (P_0 != null) ? (P_0.DisplayText, true) : default((string, bool)), (AccountStatementMonthOption P_0, string P_1) =>
			{
				if (P_0 != null)
				{
					P_0.DisplayText = P_1;
				}
			}, new Tuple<Func<AccountStatementMonthOption, object>, string>[1]
			{
				new Tuple<Func<AccountStatementMonthOption, object>, string>((AccountStatementMonthOption P_0) => P_0, "DisplayText")
			});
			bindingExtension3.TypedBinding.Mode = bindingExtension3.Mode;
			bindingExtension3.TypedBinding.Converter = bindingExtension3.Converter;
			bindingExtension3.TypedBinding.ConverterParameter = bindingExtension3.ConverterParameter;
			bindingExtension3.TypedBinding.StringFormat = bindingExtension3.StringFormat;
			bindingExtension3.TypedBinding.Source = bindingExtension3.Source;
			bindingExtension3.TypedBinding.UpdateSourceEventName = bindingExtension3.UpdateSourceEventName;
			bindingExtension3.TypedBinding.FallbackValue = bindingExtension3.FallbackValue;
			bindingExtension3.TypedBinding.TargetNullValue = bindingExtension3.TargetNullValue;
			BindingBase typedBinding2 = bindingExtension3.TypedBinding;
			label.SetBinding(Label.TextProperty, typedBinding2);
			dynamicResourceExtension.Key = "TxtContrast";
			XamlServiceProvider xamlServiceProvider2 = new XamlServiceProvider();
			xamlServiceProvider2.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(76, 37)));
			DynamicResource dynamicResource = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension).ProvideValue((IServiceProvider)xamlServiceProvider2);
			((IDynamicResourceHandler)label).SetDynamicResource(Label.TextColorProperty, dynamicResource.Key);
			label.SetValue(Label.FontSizeProperty, 16.0);
			label.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
			grid.Children.Add(label);
			radioButton.SetValue(Grid.ColumnProperty, 1);
			bindingExtension4.Path = "IsSelected";
			bindingExtension4.TypedBinding = new TypedBinding<AccountStatementMonthOption, bool>((AccountStatementMonthOption P_0) => (P_0 != null) ? (P_0.IsSelected, true) : default((bool, bool)), (AccountStatementMonthOption P_0, bool P_1) =>
			{
				if (P_0 != null)
				{
					P_0.IsSelected = P_1;
				}
			}, new Tuple<Func<AccountStatementMonthOption, object>, string>[1]
			{
				new Tuple<Func<AccountStatementMonthOption, object>, string>((AccountStatementMonthOption P_0) => P_0, "IsSelected")
			});
			bindingExtension4.TypedBinding.Mode = bindingExtension4.Mode;
			bindingExtension4.TypedBinding.Converter = bindingExtension4.Converter;
			bindingExtension4.TypedBinding.ConverterParameter = bindingExtension4.ConverterParameter;
			bindingExtension4.TypedBinding.StringFormat = bindingExtension4.StringFormat;
			bindingExtension4.TypedBinding.Source = bindingExtension4.Source;
			bindingExtension4.TypedBinding.UpdateSourceEventName = bindingExtension4.UpdateSourceEventName;
			bindingExtension4.TypedBinding.FallbackValue = bindingExtension4.FallbackValue;
			bindingExtension4.TypedBinding.TargetNullValue = bindingExtension4.TargetNullValue;
			BindingBase typedBinding3 = bindingExtension4.TypedBinding;
			radioButton.SetBinding(RadioButton.IsCheckedProperty, typedBinding3);
			radioButton.SetValue(VisualElement.InputTransparentProperty, true);
			dynamicResourceExtension2.Key = "BgFrameContent";
			XamlServiceProvider xamlServiceProvider3 = new XamlServiceProvider();
			xamlServiceProvider3.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(83, 37)));
			DynamicResource dynamicResource2 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension2).ProvideValue((IServiceProvider)xamlServiceProvider3);
			((IDynamicResourceHandler)radioButton).SetDynamicResource(VisualElement.BackgroundProperty, dynamicResource2.Key);
			radioButton.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
			radioButton.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
			grid.Children.Add(radioButton);
			return grid;
		}
	}

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Border PopupContainer;

	public AccountStatementMonthPopup(AccountStatementMonthPopupViewModel vm)
	{
		InitializeComponent();
		vm.Configure();
		vm.OnContinue = async (AccountStatementMonthOption option) =>
		{
			await CloseAsync(option);
		};
		vm.OnCancel = async () =>
		{
			await CloseAsync(null);
		};
		BindingContext = vm;
	}

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	[MemberNotNull("PopupContainer")]
	private void InitializeComponent()
	{
		DynamicResourceExtension dynamicResourceExtension = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension2 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension3 = new DynamicResourceExtension();
		BindingExtension bindingExtension = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension4 = new DynamicResourceExtension();
		Label label = new Label();
		string value = "\uf057";
		DynamicResourceExtension dynamicResourceExtension5 = new DynamicResourceExtension();
		BindingExtension bindingExtension2 = new BindingExtension();
		TapGestureRecognizer tapGestureRecognizer = new TapGestureRecognizer();
		Label label2 = new Label();
		Grid grid = new Grid();
		DynamicResourceExtension dynamicResourceExtension6 = new DynamicResourceExtension();
		BoxView boxView = new BoxView();
		BindingExtension bindingExtension3 = new BindingExtension();
		DataTemplate dataTemplate = new DataTemplate();
		CollectionView collectionView = new CollectionView();
		BindingExtension bindingExtension4 = new BindingExtension();
		BindingExtension bindingExtension5 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension7 = new DynamicResourceExtension();
		Button button = new Button();
		Grid grid2 = new Grid();
		Border border = new Border();
		Grid grid3 = new Grid();
		AccountStatementMonthPopup accountStatementMonthPopup;
		NameScope nameScope = (NameScope)(NameScope.GetNameScope(accountStatementMonthPopup = this) ?? new NameScope());
		NameScope.SetNameScope(accountStatementMonthPopup, nameScope);
		grid3.transientNamescope = nameScope;
		border.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("PopupContainer", (object)border);
		if (border.StyleId == null)
		{
			border.StyleId = "PopupContainer";
		}
		grid2.transientNamescope = nameScope;
		grid.transientNamescope = nameScope;
		label.transientNamescope = nameScope;
		label2.transientNamescope = nameScope;
		tapGestureRecognizer.transientNamescope = nameScope;
		boxView.transientNamescope = nameScope;
		collectionView.transientNamescope = nameScope;
		button.transientNamescope = nameScope;
		PopupContainer = border;
		accountStatementMonthPopup.SetValue(Popup.CanBeDismissedByTappingOutsideOfPopupProperty, true);
		accountStatementMonthPopup.SetValue(Popup.VerticalOptionsProperty, LayoutOptions.End);
		accountStatementMonthPopup.SetValue(Popup.HorizontalOptionsProperty, LayoutOptions.Fill);
		accountStatementMonthPopup.SetValue(TemplatedView.PaddingProperty, new Thickness(20.0, 30.0, 30.0, 70.0));
		accountStatementMonthPopup.SetValue(Popup.MarginProperty, new Thickness(0.0, 0.0, 0.0, -25.0));
		dynamicResourceExtension.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider = new XamlServiceProvider();
		xamlServiceProvider.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(17, 5)));
		DynamicResource dynamicResource = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension).ProvideValue((IServiceProvider)xamlServiceProvider);
		((IDynamicResourceHandler)accountStatementMonthPopup).SetDynamicResource(VisualElement.BackgroundProperty, dynamicResource.Key);
		dynamicResourceExtension2.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider2 = new XamlServiceProvider();
		xamlServiceProvider2.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(18, 5)));
		DynamicResource dynamicResource2 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension2).ProvideValue((IServiceProvider)xamlServiceProvider2);
		((IDynamicResourceHandler)accountStatementMonthPopup).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource2.Key);
		dynamicResourceExtension3.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider3 = new XamlServiceProvider();
		xamlServiceProvider3.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(22, 13)));
		DynamicResource dynamicResource3 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension3).ProvideValue((IServiceProvider)xamlServiceProvider3);
		((IDynamicResourceHandler)border).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource3.Key);
		border.SetValue(Border.StrokeThicknessProperty, 0.0);
		border.SetValue(Border.StrokeShapeProperty, new RoundRectangle
		{
			CornerRadius = new CornerRadius(28.0, 28.0, 0.0, 0.0)
		});
		border.SetValue(View.VerticalOptionsProperty, LayoutOptions.End);
		border.SetValue(Border.PaddingProperty, new Thickness(5.0));
		grid2.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(new GridLength(1.0)), new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto)));
		grid.SetValue(Grid.RowProperty, 0);
		grid.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Star), new ColumnDefinition(GridLength.Auto)));
		label.SetValue(Grid.ColumnProperty, 0);
		bindingExtension.Path = "Title";
		bindingExtension.TypedBinding = new TypedBinding<AccountStatementMonthPopupViewModel, string>((AccountStatementMonthPopupViewModel P_0) => (P_0 != null) ? (P_0.Title, true) : default((string, bool)), (AccountStatementMonthPopupViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.Title = P_1;
			}
		}, new Tuple<Func<AccountStatementMonthPopupViewModel, object>, string>[1]
		{
			new Tuple<Func<AccountStatementMonthPopupViewModel, object>, string>((AccountStatementMonthPopupViewModel P_0) => P_0, "Title")
		});
		bindingExtension.TypedBinding.Mode = bindingExtension.Mode;
		bindingExtension.TypedBinding.Converter = bindingExtension.Converter;
		bindingExtension.TypedBinding.ConverterParameter = bindingExtension.ConverterParameter;
		bindingExtension.TypedBinding.StringFormat = bindingExtension.StringFormat;
		bindingExtension.TypedBinding.Source = bindingExtension.Source;
		bindingExtension.TypedBinding.UpdateSourceEventName = bindingExtension.UpdateSourceEventName;
		bindingExtension.TypedBinding.FallbackValue = bindingExtension.FallbackValue;
		bindingExtension.TypedBinding.TargetNullValue = bindingExtension.TargetNullValue;
		BindingBase typedBinding = bindingExtension.TypedBinding;
		label.SetBinding(Label.TextProperty, typedBinding);
		dynamicResourceExtension4.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider4 = new XamlServiceProvider();
		xamlServiceProvider4.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(37, 25)));
		DynamicResource dynamicResource4 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension4).ProvideValue((IServiceProvider)xamlServiceProvider4);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextColorProperty, dynamicResource4.Key);
		label.SetValue(Label.FontSizeProperty, 18.0);
		label.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		grid.Children.Add(label);
		label2.SetValue(Grid.ColumnProperty, 2);
		label2.SetValue(Label.TextProperty, value);
		label2.SetValue(Label.FontFamilyProperty, "FASolid");
		label2.SetValue(Label.FontSizeProperty, 20.0);
		label2.SetValue(View.HorizontalOptionsProperty, LayoutOptions.End);
		label2.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		dynamicResourceExtension5.Key = "Default70";
		XamlServiceProvider xamlServiceProvider5 = new XamlServiceProvider();
		xamlServiceProvider5.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(49, 25)));
		DynamicResource dynamicResource5 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension5).ProvideValue((IServiceProvider)xamlServiceProvider5);
		((IDynamicResourceHandler)label2).SetDynamicResource(Label.TextColorProperty, dynamicResource5.Key);
		label2.SetValue(View.MarginProperty, new Thickness(0.0));
		label2.SetValue(VisualElement.BackgroundProperty, Brush.Transparent);
		label2.SetValue(Element.AutomationIdProperty, "LblCloseBtmSheet-Movements");
		bindingExtension2.Path = "CancelCommand";
		bindingExtension2.TypedBinding = new TypedBinding<AccountStatementMonthPopupViewModel, IAsyncRelayCommand>((AccountStatementMonthPopupViewModel P_0) => (P_0 != null) ? (P_0.CancelCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<AccountStatementMonthPopupViewModel, object>, string>[1]
		{
			new Tuple<Func<AccountStatementMonthPopupViewModel, object>, string>((AccountStatementMonthPopupViewModel P_0) => P_0, "CancelCommand")
		});
		bindingExtension2.TypedBinding.Mode = bindingExtension2.Mode;
		bindingExtension2.TypedBinding.Converter = bindingExtension2.Converter;
		bindingExtension2.TypedBinding.ConverterParameter = bindingExtension2.ConverterParameter;
		bindingExtension2.TypedBinding.StringFormat = bindingExtension2.StringFormat;
		bindingExtension2.TypedBinding.Source = bindingExtension2.Source;
		bindingExtension2.TypedBinding.UpdateSourceEventName = bindingExtension2.UpdateSourceEventName;
		bindingExtension2.TypedBinding.FallbackValue = bindingExtension2.FallbackValue;
		bindingExtension2.TypedBinding.TargetNullValue = bindingExtension2.TargetNullValue;
		BindingBase typedBinding2 = bindingExtension2.TypedBinding;
		tapGestureRecognizer.SetBinding(TapGestureRecognizer.CommandProperty, typedBinding2);
		label2.GestureRecognizers.Add(tapGestureRecognizer);
		grid.Children.Add(label2);
		grid2.Children.Add(grid);
		boxView.SetValue(Grid.RowProperty, 1);
		boxView.SetValue(VisualElement.HeightRequestProperty, 1.0);
		boxView.SetValue(View.MarginProperty, new Thickness(0.0, 20.0, 0.0, 0.0));
		dynamicResourceExtension6.Key = "Default40";
		XamlServiceProvider xamlServiceProvider6 = new XamlServiceProvider();
		xamlServiceProvider6.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(63, 21)));
		DynamicResource dynamicResource6 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension6).ProvideValue((IServiceProvider)xamlServiceProvider6);
		((IDynamicResourceHandler)boxView).SetDynamicResource(BoxView.ColorProperty, dynamicResource6.Key);
		grid2.Children.Add(boxView);
		collectionView.SetValue(Grid.RowProperty, 2);
		collectionView.SetValue(SelectableItemsView.SelectionModeProperty, SelectionMode.None);
		bindingExtension3.Path = "Options";
		bindingExtension3.TypedBinding = new TypedBinding<AccountStatementMonthPopupViewModel, ObservableCollection<AccountStatementMonthOption>>((AccountStatementMonthPopupViewModel P_0) => (P_0 != null) ? (P_0.Options, true) : default((ObservableCollection<AccountStatementMonthOption>, bool)), (AccountStatementMonthPopupViewModel P_0, ObservableCollection<AccountStatementMonthOption> P_1) =>
		{
			if (P_0 != null)
			{
				P_0.Options = P_1;
			}
		}, new Tuple<Func<AccountStatementMonthPopupViewModel, object>, string>[1]
		{
			new Tuple<Func<AccountStatementMonthPopupViewModel, object>, string>((AccountStatementMonthPopupViewModel P_0) => P_0, "Options")
		});
		bindingExtension3.TypedBinding.Mode = bindingExtension3.Mode;
		bindingExtension3.TypedBinding.Converter = bindingExtension3.Converter;
		bindingExtension3.TypedBinding.ConverterParameter = bindingExtension3.ConverterParameter;
		bindingExtension3.TypedBinding.StringFormat = bindingExtension3.StringFormat;
		bindingExtension3.TypedBinding.Source = bindingExtension3.Source;
		bindingExtension3.TypedBinding.UpdateSourceEventName = bindingExtension3.UpdateSourceEventName;
		bindingExtension3.TypedBinding.FallbackValue = bindingExtension3.FallbackValue;
		bindingExtension3.TypedBinding.TargetNullValue = bindingExtension3.TargetNullValue;
		BindingBase typedBinding3 = bindingExtension3.TypedBinding;
		collectionView.SetBinding(ItemsView.ItemsSourceProperty, typedBinding3);
		collectionView.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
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
		object[] array = new object[0 + 6];
		array[0] = dataTemplate;
		array[1] = collectionView;
		array[2] = grid2;
		array[3] = border;
		array[4] = grid3;
		array[5] = accountStatementMonthPopup;
		object[] parentValues = array;
		AccountStatementMonthPopup root = accountStatementMonthPopup;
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
			Type typeFromHandle = typeof(AccountStatementMonthPopupViewModel);
			RelativeSourceExtension relativeSourceExtension = new RelativeSourceExtension();
			BindingExtension bindingExtension6 = new BindingExtension();
			BindingExtension bindingExtension7 = new BindingExtension();
			TapGestureRecognizer tapGestureRecognizer2 = new TapGestureRecognizer();
			BindingExtension bindingExtension8 = new BindingExtension();
			DynamicResourceExtension dynamicResourceExtension8 = new DynamicResourceExtension();
			Label label3 = new Label();
			BindingExtension bindingExtension9 = new BindingExtension();
			DynamicResourceExtension dynamicResourceExtension9 = new DynamicResourceExtension();
			RadioButton radioButton = new RadioButton();
			Grid grid4 = new Grid();
			NameScope value2 = new NameScope();
			NameScope.SetNameScope(grid4, value2);
			tapGestureRecognizer2.transientNamescope = value2;
			label3.transientNamescope = value2;
			radioButton.transientNamescope = value2;
			grid4.SetValue(Microsoft.Maui.Controls.Layout.PaddingProperty, new Thickness(10.0, 10.0));
			grid4.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Star), new ColumnDefinition(GridLength.Auto)));
			relativeSourceExtension.AncestorType = typeFromHandle;
			RelativeBindingSource source = ((IMarkupExtension<RelativeBindingSource>)relativeSourceExtension).ProvideValue((IServiceProvider)null);
			bindingExtension6.Source = source;
			bindingExtension6.Path = "SelectOptionCommand";
			XamlServiceProvider xamlServiceProvider8 = new XamlServiceProvider();
			Type? typeFromHandle2 = typeof(IXamlTypeResolver);
			XmlNamespaceResolver xmlNamespaceResolver = new XmlNamespaceResolver();
			xmlNamespaceResolver.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
			xmlNamespaceResolver.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
			xmlNamespaceResolver.Add("toolkit", "http://schemas.microsoft.com/dotnet/2022/maui/toolkit");
			xmlNamespaceResolver.Add("models", "clr-namespace:Colibri.App.Models.Popups");
			xmlNamespaceResolver.Add("vm", "clr-namespace:Colibri.App.ViewModels.Popups");
			xmlNamespaceResolver.Add("icons", "clr-namespace:Colibri.App.Models");
			xamlServiceProvider8.Add(typeFromHandle2, new XamlTypeResolver(xmlNamespaceResolver, typeof(_003CInitializeComponent_003E_anonXamlCDataTemplate_16).Assembly));
			BindingBase binding = ((IMarkupExtension<BindingBase>)bindingExtension6).ProvideValue((IServiceProvider)xamlServiceProvider8);
			tapGestureRecognizer2.SetBinding(TapGestureRecognizer.CommandProperty, binding);
			bindingExtension7.Path = ".";
			bindingExtension7.TypedBinding = new TypedBinding<AccountStatementMonthOption, AccountStatementMonthOption>((AccountStatementMonthOption P_0) => (P_0, true), null, null);
			bindingExtension7.TypedBinding.Mode = bindingExtension7.Mode;
			bindingExtension7.TypedBinding.Converter = bindingExtension7.Converter;
			bindingExtension7.TypedBinding.ConverterParameter = bindingExtension7.ConverterParameter;
			bindingExtension7.TypedBinding.StringFormat = bindingExtension7.StringFormat;
			bindingExtension7.TypedBinding.Source = bindingExtension7.Source;
			bindingExtension7.TypedBinding.UpdateSourceEventName = bindingExtension7.UpdateSourceEventName;
			bindingExtension7.TypedBinding.FallbackValue = bindingExtension7.FallbackValue;
			bindingExtension7.TypedBinding.TargetNullValue = bindingExtension7.TargetNullValue;
			BindingBase typedBinding6 = bindingExtension7.TypedBinding;
			tapGestureRecognizer2.SetBinding(TapGestureRecognizer.CommandParameterProperty, typedBinding6);
			grid4.GestureRecognizers.Add(tapGestureRecognizer2);
			label3.SetValue(Grid.ColumnProperty, 0);
			bindingExtension8.Path = "DisplayText";
			bindingExtension8.TypedBinding = new TypedBinding<AccountStatementMonthOption, string>((AccountStatementMonthOption P_0) => (P_0 != null) ? (P_0.DisplayText, true) : default((string, bool)), (AccountStatementMonthOption P_0, string P_1) =>
			{
				if (P_0 != null)
				{
					P_0.DisplayText = P_1;
				}
			}, new Tuple<Func<AccountStatementMonthOption, object>, string>[1]
			{
				new Tuple<Func<AccountStatementMonthOption, object>, string>((AccountStatementMonthOption P_0) => P_0, "DisplayText")
			});
			bindingExtension8.TypedBinding.Mode = bindingExtension8.Mode;
			bindingExtension8.TypedBinding.Converter = bindingExtension8.Converter;
			bindingExtension8.TypedBinding.ConverterParameter = bindingExtension8.ConverterParameter;
			bindingExtension8.TypedBinding.StringFormat = bindingExtension8.StringFormat;
			bindingExtension8.TypedBinding.Source = bindingExtension8.Source;
			bindingExtension8.TypedBinding.UpdateSourceEventName = bindingExtension8.UpdateSourceEventName;
			bindingExtension8.TypedBinding.FallbackValue = bindingExtension8.FallbackValue;
			bindingExtension8.TypedBinding.TargetNullValue = bindingExtension8.TargetNullValue;
			BindingBase typedBinding7 = bindingExtension8.TypedBinding;
			label3.SetBinding(Label.TextProperty, typedBinding7);
			dynamicResourceExtension8.Key = "TxtContrast";
			XamlServiceProvider xamlServiceProvider9 = new XamlServiceProvider();
			xamlServiceProvider9.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(76, 37)));
			DynamicResource dynamicResource8 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension8).ProvideValue((IServiceProvider)xamlServiceProvider9);
			((IDynamicResourceHandler)label3).SetDynamicResource(Label.TextColorProperty, dynamicResource8.Key);
			label3.SetValue(Label.FontSizeProperty, 16.0);
			label3.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
			grid4.Children.Add(label3);
			radioButton.SetValue(Grid.ColumnProperty, 1);
			bindingExtension9.Path = "IsSelected";
			bindingExtension9.TypedBinding = new TypedBinding<AccountStatementMonthOption, bool>((AccountStatementMonthOption P_0) => (P_0 != null) ? (P_0.IsSelected, true) : default((bool, bool)), (AccountStatementMonthOption P_0, bool P_1) =>
			{
				if (P_0 != null)
				{
					P_0.IsSelected = P_1;
				}
			}, new Tuple<Func<AccountStatementMonthOption, object>, string>[1]
			{
				new Tuple<Func<AccountStatementMonthOption, object>, string>((AccountStatementMonthOption P_0) => P_0, "IsSelected")
			});
			bindingExtension9.TypedBinding.Mode = bindingExtension9.Mode;
			bindingExtension9.TypedBinding.Converter = bindingExtension9.Converter;
			bindingExtension9.TypedBinding.ConverterParameter = bindingExtension9.ConverterParameter;
			bindingExtension9.TypedBinding.StringFormat = bindingExtension9.StringFormat;
			bindingExtension9.TypedBinding.Source = bindingExtension9.Source;
			bindingExtension9.TypedBinding.UpdateSourceEventName = bindingExtension9.UpdateSourceEventName;
			bindingExtension9.TypedBinding.FallbackValue = bindingExtension9.FallbackValue;
			bindingExtension9.TypedBinding.TargetNullValue = bindingExtension9.TargetNullValue;
			BindingBase typedBinding8 = bindingExtension9.TypedBinding;
			radioButton.SetBinding(RadioButton.IsCheckedProperty, typedBinding8);
			radioButton.SetValue(VisualElement.InputTransparentProperty, true);
			dynamicResourceExtension9.Key = "BgFrameContent";
			XamlServiceProvider xamlServiceProvider10 = new XamlServiceProvider();
			xamlServiceProvider10.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(83, 37)));
			DynamicResource dynamicResource9 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension9).ProvideValue((IServiceProvider)xamlServiceProvider10);
			((IDynamicResourceHandler)radioButton).SetDynamicResource(VisualElement.BackgroundProperty, dynamicResource9.Key);
			radioButton.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
			radioButton.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
			grid4.Children.Add(radioButton);
			return grid4;
		};
		collectionView.SetValue(ItemsView.ItemTemplateProperty, dataTemplate);
		grid2.Children.Add(collectionView);
		button.SetValue(Grid.RowProperty, 3);
		bindingExtension4.Path = "ContinueText";
		bindingExtension4.TypedBinding = new TypedBinding<AccountStatementMonthPopupViewModel, string>((AccountStatementMonthPopupViewModel P_0) => (P_0 != null) ? (P_0.ContinueText, true) : default((string, bool)), (AccountStatementMonthPopupViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.ContinueText = P_1;
			}
		}, new Tuple<Func<AccountStatementMonthPopupViewModel, object>, string>[1]
		{
			new Tuple<Func<AccountStatementMonthPopupViewModel, object>, string>((AccountStatementMonthPopupViewModel P_0) => P_0, "ContinueText")
		});
		bindingExtension4.TypedBinding.Mode = bindingExtension4.Mode;
		bindingExtension4.TypedBinding.Converter = bindingExtension4.Converter;
		bindingExtension4.TypedBinding.ConverterParameter = bindingExtension4.ConverterParameter;
		bindingExtension4.TypedBinding.StringFormat = bindingExtension4.StringFormat;
		bindingExtension4.TypedBinding.Source = bindingExtension4.Source;
		bindingExtension4.TypedBinding.UpdateSourceEventName = bindingExtension4.UpdateSourceEventName;
		bindingExtension4.TypedBinding.FallbackValue = bindingExtension4.FallbackValue;
		bindingExtension4.TypedBinding.TargetNullValue = bindingExtension4.TargetNullValue;
		BindingBase typedBinding4 = bindingExtension4.TypedBinding;
		button.SetBinding(Button.TextProperty, typedBinding4);
		bindingExtension5.Path = "ContinueCommand";
		bindingExtension5.TypedBinding = new TypedBinding<AccountStatementMonthPopupViewModel, IAsyncRelayCommand>((AccountStatementMonthPopupViewModel P_0) => (P_0 != null) ? (P_0.ContinueCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<AccountStatementMonthPopupViewModel, object>, string>[1]
		{
			new Tuple<Func<AccountStatementMonthPopupViewModel, object>, string>((AccountStatementMonthPopupViewModel P_0) => P_0, "ContinueCommand")
		});
		bindingExtension5.TypedBinding.Mode = bindingExtension5.Mode;
		bindingExtension5.TypedBinding.Converter = bindingExtension5.Converter;
		bindingExtension5.TypedBinding.ConverterParameter = bindingExtension5.ConverterParameter;
		bindingExtension5.TypedBinding.StringFormat = bindingExtension5.StringFormat;
		bindingExtension5.TypedBinding.Source = bindingExtension5.Source;
		bindingExtension5.TypedBinding.UpdateSourceEventName = bindingExtension5.UpdateSourceEventName;
		bindingExtension5.TypedBinding.FallbackValue = bindingExtension5.FallbackValue;
		bindingExtension5.TypedBinding.TargetNullValue = bindingExtension5.TargetNullValue;
		BindingBase typedBinding5 = bindingExtension5.TypedBinding;
		button.SetBinding(Button.CommandProperty, typedBinding5);
		dynamicResourceExtension7.Key = "PrimaryButtonStyle";
		XamlServiceProvider xamlServiceProvider7 = new XamlServiceProvider();
		xamlServiceProvider7.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(100, 21)));
		DynamicResource dynamicResource7 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension7).ProvideValue((IServiceProvider)xamlServiceProvider7);
		((IDynamicResourceHandler)button).SetDynamicResource(VisualElement.StyleProperty, dynamicResource7.Key);
		button.SetValue(VisualElement.HeightRequestProperty, 48.0);
		button.SetValue(View.MarginProperty, new Thickness(0.0));
		grid2.Children.Add(button);
		border.SetValue(Border.ContentProperty, grid2);
		grid3.Children.Add(border);
		accountStatementMonthPopup.SetValue(ContentView.ContentProperty, grid3);
	}
}
