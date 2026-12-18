using System;
using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Diagnostics.CodeAnalysis;
using System.Runtime.CompilerServices;
using Colibri.App.Models.Controls;
using Colibri.App.ViewModels.Popups;
using CommunityToolkit.Maui.Views;
using CommunityToolkit.Mvvm.Input;
using Microsoft.Maui;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Controls.Internals;
using Microsoft.Maui.Controls.Xaml;
using Microsoft.Maui.Controls.Xaml.Internals;
using Microsoft.Maui.Devices;
using Microsoft.Maui.Graphics;

namespace Colibri.App.Controls.Alert;

[XamlFilePath("Controls/Alert/PickerPopup.xaml")]
public class PickerPopup : Popup<PickerItem>
{
	[CompilerGenerated]
	private sealed class _003CInitializeComponent_003E_anonXamlCDataTemplate_0
	{
		internal object[] parentValues;

		internal PickerPopup root;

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
			BindingExtension bindingExtension = new BindingExtension();
			DynamicResourceExtension dynamicResourceExtension = new DynamicResourceExtension();
			Type typeFromHandle = typeof(PickerPopupViewModel);
			RelativeSourceExtension relativeSourceExtension = new RelativeSourceExtension();
			BindingExtension bindingExtension2 = new BindingExtension();
			BindingExtension bindingExtension3 = new BindingExtension();
			TapGestureRecognizer tapGestureRecognizer = new TapGestureRecognizer();
			Microsoft.Maui.Controls.Label label = new Microsoft.Maui.Controls.Label();
			StackLayout stackLayout = new StackLayout();
			NameScope nameScope65 = new NameScope();
			NameScope.SetNameScope(stackLayout, nameScope65);
			label.transientNamescope = nameScope65;
			tapGestureRecognizer.transientNamescope = nameScope65;
			stackLayout.SetValue(StackBase.SpacingProperty, 0.0);
			bindingExtension.Path = "Text";
			bindingExtension.TypedBinding = new TypedBinding<PickerItem, string>((PickerItem P_0) => (P_0 != null) ? (P_0.Text, true) : default((string, bool)), (PickerItem P_0, string P_1) =>
			{
				if (P_0 != null)
				{
					P_0.Text = P_1;
				}
			}, new Tuple<Func<PickerItem, object>, string>[1]
			{
				new Tuple<Func<PickerItem, object>, string>((PickerItem P_0) => P_0, "Text")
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
			label.SetBinding(Microsoft.Maui.Controls.Label.TextProperty, typedBinding);
			dynamicResourceExtension.Key = "TxtContrast";
			XamlServiceProvider xamlServiceProvider = new XamlServiceProvider();
			xamlServiceProvider.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(47, 29)));
			DynamicResource dynamicResource = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension).ProvideValue((IServiceProvider)xamlServiceProvider);
			((IDynamicResourceHandler)label).SetDynamicResource(Microsoft.Maui.Controls.Label.TextColorProperty, dynamicResource.Key);
			label.SetValue(Microsoft.Maui.Controls.Label.FontSizeProperty, 15.0);
			label.SetValue(Microsoft.Maui.Controls.Label.PaddingProperty, new Thickness(16.0, 14.0));
			label.SetValue(Microsoft.Maui.Controls.Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
			label.SetValue(Microsoft.Maui.Controls.Label.VerticalTextAlignmentProperty, TextAlignment.Center);
			relativeSourceExtension.AncestorType = typeFromHandle;
			RelativeBindingSource source = ((IMarkupExtension<RelativeBindingSource>)relativeSourceExtension).ProvideValue((IServiceProvider)null);
			bindingExtension2.Source = source;
			bindingExtension2.Path = "SelectOptionCommand";
			XamlServiceProvider xamlServiceProvider2 = new XamlServiceProvider();
			Type? typeFromHandle2 = typeof(IXamlTypeResolver);
			XmlNamespaceResolver xmlNamespaceResolver = new XmlNamespaceResolver();
			xmlNamespaceResolver.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
			xmlNamespaceResolver.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
			xmlNamespaceResolver.Add("toolkit", "http://schemas.microsoft.com/dotnet/2022/maui/toolkit");
			xmlNamespaceResolver.Add("vm", "clr-namespace:Colibri.App.ViewModels.Popups");
			xmlNamespaceResolver.Add("controls", "clr-namespace:Colibri.App.Models.Controls");
			xamlServiceProvider2.Add(typeFromHandle2, new XamlTypeResolver(xmlNamespaceResolver, typeof(_003CInitializeComponent_003E_anonXamlCDataTemplate_0).Assembly));
			BindingBase binding = ((IMarkupExtension<BindingBase>)bindingExtension2).ProvideValue((IServiceProvider)xamlServiceProvider2);
			tapGestureRecognizer.SetBinding(TapGestureRecognizer.CommandProperty, binding);
			bindingExtension3.Path = ".";
			bindingExtension3.TypedBinding = new TypedBinding<PickerItem, PickerItem>((PickerItem P_0) => (P_0, true), null, null);
			bindingExtension3.TypedBinding.Mode = bindingExtension3.Mode;
			bindingExtension3.TypedBinding.Converter = bindingExtension3.Converter;
			bindingExtension3.TypedBinding.ConverterParameter = bindingExtension3.ConverterParameter;
			bindingExtension3.TypedBinding.StringFormat = bindingExtension3.StringFormat;
			bindingExtension3.TypedBinding.Source = bindingExtension3.Source;
			bindingExtension3.TypedBinding.UpdateSourceEventName = bindingExtension3.UpdateSourceEventName;
			bindingExtension3.TypedBinding.FallbackValue = bindingExtension3.FallbackValue;
			bindingExtension3.TypedBinding.TargetNullValue = bindingExtension3.TargetNullValue;
			BindingBase typedBinding2 = bindingExtension3.TypedBinding;
			tapGestureRecognizer.SetBinding(TapGestureRecognizer.CommandParameterProperty, typedBinding2);
			label.GestureRecognizers.Add(tapGestureRecognizer);
			stackLayout.Children.Add(label);
			return stackLayout;
		}
	}

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Microsoft.Maui.Controls.Label PopupTitleLabel;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private BoxView TopSeparator;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private StackLayout OptionsStack;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private BoxView BottomSeparator;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Microsoft.Maui.Controls.Button CancelButton;

	public PickerPopup(string title, List<PickerItem> options, string cancelText = null)
	{
		InitializeComponent();
		PickerPopupViewModel bindingContext = new PickerPopupViewModel(title, options, cancelText)
		{
			OnOptionSelected = async (PickerItem item) =>
			{
				await CloseAsync(item);
			},
			OnCancel = async () =>
			{
				await CloseAsync(null);
			}
		};
		BindingContext = bindingContext;
		double num = DeviceDisplay.Current.MainDisplayInfo.Width / DeviceDisplay.Current.MainDisplayInfo.Density;
		Content.WidthRequest = num - 40.0;
	}

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	[MemberNotNull("PopupTitleLabel")]
	[MemberNotNull("TopSeparator")]
	[MemberNotNull("OptionsStack")]
	[MemberNotNull("BottomSeparator")]
	[MemberNotNull("CancelButton")]
	private void InitializeComponent()
	{
		DynamicResourceExtension dynamicResourceExtension = new DynamicResourceExtension();
		BindingExtension bindingExtension = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension2 = new DynamicResourceExtension();
		BindingExtension bindingExtension2 = new BindingExtension();
		Microsoft.Maui.Controls.Label label = new Microsoft.Maui.Controls.Label();
		DynamicResourceExtension dynamicResourceExtension3 = new DynamicResourceExtension();
		BindingExtension bindingExtension3 = new BindingExtension();
		BoxView boxView = new BoxView();
		BindingExtension bindingExtension4 = new BindingExtension();
		DataTemplate dataTemplate = new DataTemplate();
		StackLayout stackLayout = new StackLayout();
		DynamicResourceExtension dynamicResourceExtension4 = new DynamicResourceExtension();
		BoxView boxView2 = new BoxView();
		BindingExtension bindingExtension5 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension5 = new DynamicResourceExtension();
		BindingExtension bindingExtension6 = new BindingExtension();
		Microsoft.Maui.Controls.Button button = new Microsoft.Maui.Controls.Button();
		Grid grid = new Grid();
		VerticalStackLayout verticalStackLayout = new VerticalStackLayout();
		PickerPopup pickerPopup;
		NameScope nameScope = (NameScope)(NameScope.GetNameScope(pickerPopup = this) ?? new NameScope());
		NameScope.SetNameScope(pickerPopup, nameScope);
		verticalStackLayout.transientNamescope = nameScope;
		grid.transientNamescope = nameScope;
		label.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("PopupTitleLabel", (object)label);
		if (label.StyleId == null)
		{
			label.StyleId = "PopupTitleLabel";
		}
		boxView.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("TopSeparator", (object)boxView);
		if (boxView.StyleId == null)
		{
			boxView.StyleId = "TopSeparator";
		}
		stackLayout.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("OptionsStack", (object)stackLayout);
		if (stackLayout.StyleId == null)
		{
			stackLayout.StyleId = "OptionsStack";
		}
		boxView2.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("BottomSeparator", (object)boxView2);
		if (boxView2.StyleId == null)
		{
			boxView2.StyleId = "BottomSeparator";
		}
		button.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("CancelButton", (object)button);
		if (button.StyleId == null)
		{
			button.StyleId = "CancelButton";
		}
		PopupTitleLabel = label;
		TopSeparator = boxView;
		OptionsStack = stackLayout;
		BottomSeparator = boxView2;
		CancelButton = button;
		pickerPopup.SetValue(Popup.CanBeDismissedByTappingOutsideOfPopupProperty, true);
		pickerPopup.SetValue(TemplatedView.PaddingProperty, new Thickness(0.0));
		pickerPopup.SetValue(Popup.MarginProperty, new Thickness(0.0));
		dynamicResourceExtension.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider = new XamlServiceProvider();
		xamlServiceProvider.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(16, 9)));
		DynamicResource dynamicResource = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension).ProvideValue((IServiceProvider)xamlServiceProvider);
		((IDynamicResourceHandler)grid).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource.Key);
		grid.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(new GridLength(1.0)), new RowDefinition(GridLength.Auto), new RowDefinition(new GridLength(1.0)), new RowDefinition(GridLength.Auto)));
		label.SetValue(Grid.RowProperty, 0);
		bindingExtension.Path = "Title";
		bindingExtension.TypedBinding = new TypedBinding<PickerPopupViewModel, string>((PickerPopupViewModel P_0) => (P_0 != null) ? (P_0.Title, true) : default((string, bool)), (PickerPopupViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.Title = P_1;
			}
		}, new Tuple<Func<PickerPopupViewModel, object>, string>[1]
		{
			new Tuple<Func<PickerPopupViewModel, object>, string>((PickerPopupViewModel P_0) => P_0, "Title")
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
		label.SetBinding(Microsoft.Maui.Controls.Label.TextProperty, typedBinding);
		label.SetValue(Microsoft.Maui.Controls.Label.FontAttributesProperty, FontAttributes.Bold);
		dynamicResourceExtension2.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider2 = new XamlServiceProvider();
		xamlServiceProvider2.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(24, 13)));
		DynamicResource dynamicResource2 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension2).ProvideValue((IServiceProvider)xamlServiceProvider2);
		((IDynamicResourceHandler)label).SetDynamicResource(Microsoft.Maui.Controls.Label.TextColorProperty, dynamicResource2.Key);
		label.SetValue(Microsoft.Maui.Controls.Label.HorizontalTextAlignmentProperty, TextAlignment.Center);
		label.SetValue(Microsoft.Maui.Controls.Label.PaddingProperty, new Thickness(16.0, 16.0));
		bindingExtension2.Path = "HasTitle";
		bindingExtension2.TypedBinding = new TypedBinding<PickerPopupViewModel, bool>((PickerPopupViewModel P_0) => (P_0 != null) ? (P_0.HasTitle, true) : default((bool, bool)), null, new Tuple<Func<PickerPopupViewModel, object>, string>[1]
		{
			new Tuple<Func<PickerPopupViewModel, object>, string>((PickerPopupViewModel P_0) => P_0, "HasTitle")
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
		label.SetBinding(VisualElement.IsVisibleProperty, typedBinding2);
		grid.Children.Add(label);
		boxView.SetValue(Grid.RowProperty, 1);
		dynamicResourceExtension3.Key = "Default40";
		XamlServiceProvider xamlServiceProvider3 = new XamlServiceProvider();
		xamlServiceProvider3.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(32, 13)));
		DynamicResource dynamicResource3 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension3).ProvideValue((IServiceProvider)xamlServiceProvider3);
		((IDynamicResourceHandler)boxView).SetDynamicResource(BoxView.ColorProperty, dynamicResource3.Key);
		boxView.SetValue(VisualElement.HeightRequestProperty, 1.0);
		boxView.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Fill);
		bindingExtension3.Path = "HasTitle";
		bindingExtension3.TypedBinding = new TypedBinding<PickerPopupViewModel, bool>((PickerPopupViewModel P_0) => (P_0 != null) ? (P_0.HasTitle, true) : default((bool, bool)), null, new Tuple<Func<PickerPopupViewModel, object>, string>[1]
		{
			new Tuple<Func<PickerPopupViewModel, object>, string>((PickerPopupViewModel P_0) => P_0, "HasTitle")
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
		boxView.SetBinding(VisualElement.IsVisibleProperty, typedBinding3);
		grid.Children.Add(boxView);
		stackLayout.SetValue(Grid.RowProperty, 2);
		stackLayout.SetValue(StackBase.SpacingProperty, 0.0);
		bindingExtension4.Path = "Options";
		bindingExtension4.TypedBinding = new TypedBinding<PickerPopupViewModel, List<PickerItem>>((PickerPopupViewModel P_0) => (P_0 != null) ? (P_0.Options, true) : default((List<PickerItem>, bool)), (PickerPopupViewModel P_0, List<PickerItem> P_1) =>
		{
			if (P_0 != null)
			{
				P_0.Options = P_1;
			}
		}, new Tuple<Func<PickerPopupViewModel, object>, string>[1]
		{
			new Tuple<Func<PickerPopupViewModel, object>, string>((PickerPopupViewModel P_0) => P_0, "Options")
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
		stackLayout.SetBinding(BindableLayout.ItemsSourceProperty, typedBinding4);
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
		object[] array = new object[0 + 5];
		array[0] = dataTemplate;
		array[1] = stackLayout;
		array[2] = grid;
		array[3] = verticalStackLayout;
		array[4] = pickerPopup;
		object[] parentValues = array;
		PickerPopup root = pickerPopup;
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
			BindingExtension bindingExtension7 = new BindingExtension();
			DynamicResourceExtension dynamicResourceExtension6 = new DynamicResourceExtension();
			Type typeFromHandle = typeof(PickerPopupViewModel);
			RelativeSourceExtension relativeSourceExtension = new RelativeSourceExtension();
			BindingExtension bindingExtension8 = new BindingExtension();
			BindingExtension bindingExtension9 = new BindingExtension();
			TapGestureRecognizer tapGestureRecognizer = new TapGestureRecognizer();
			Microsoft.Maui.Controls.Label label2 = new Microsoft.Maui.Controls.Label();
			StackLayout stackLayout2 = new StackLayout();
			NameScope value = new NameScope();
			NameScope.SetNameScope(stackLayout2, value);
			label2.transientNamescope = value;
			tapGestureRecognizer.transientNamescope = value;
			stackLayout2.SetValue(StackBase.SpacingProperty, 0.0);
			bindingExtension7.Path = "Text";
			bindingExtension7.TypedBinding = new TypedBinding<PickerItem, string>((PickerItem P_0) => (P_0 != null) ? (P_0.Text, true) : default((string, bool)), (PickerItem P_0, string P_1) =>
			{
				if (P_0 != null)
				{
					P_0.Text = P_1;
				}
			}, new Tuple<Func<PickerItem, object>, string>[1]
			{
				new Tuple<Func<PickerItem, object>, string>((PickerItem P_0) => P_0, "Text")
			});
			bindingExtension7.TypedBinding.Mode = bindingExtension7.Mode;
			bindingExtension7.TypedBinding.Converter = bindingExtension7.Converter;
			bindingExtension7.TypedBinding.ConverterParameter = bindingExtension7.ConverterParameter;
			bindingExtension7.TypedBinding.StringFormat = bindingExtension7.StringFormat;
			bindingExtension7.TypedBinding.Source = bindingExtension7.Source;
			bindingExtension7.TypedBinding.UpdateSourceEventName = bindingExtension7.UpdateSourceEventName;
			bindingExtension7.TypedBinding.FallbackValue = bindingExtension7.FallbackValue;
			bindingExtension7.TypedBinding.TargetNullValue = bindingExtension7.TargetNullValue;
			BindingBase typedBinding7 = bindingExtension7.TypedBinding;
			label2.SetBinding(Microsoft.Maui.Controls.Label.TextProperty, typedBinding7);
			dynamicResourceExtension6.Key = "TxtContrast";
			XamlServiceProvider xamlServiceProvider6 = new XamlServiceProvider();
			xamlServiceProvider6.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(47, 29)));
			DynamicResource dynamicResource6 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension6).ProvideValue((IServiceProvider)xamlServiceProvider6);
			((IDynamicResourceHandler)label2).SetDynamicResource(Microsoft.Maui.Controls.Label.TextColorProperty, dynamicResource6.Key);
			label2.SetValue(Microsoft.Maui.Controls.Label.FontSizeProperty, 15.0);
			label2.SetValue(Microsoft.Maui.Controls.Label.PaddingProperty, new Thickness(16.0, 14.0));
			label2.SetValue(Microsoft.Maui.Controls.Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
			label2.SetValue(Microsoft.Maui.Controls.Label.VerticalTextAlignmentProperty, TextAlignment.Center);
			relativeSourceExtension.AncestorType = typeFromHandle;
			RelativeBindingSource source = ((IMarkupExtension<RelativeBindingSource>)relativeSourceExtension).ProvideValue((IServiceProvider)null);
			bindingExtension8.Source = source;
			bindingExtension8.Path = "SelectOptionCommand";
			XamlServiceProvider xamlServiceProvider7 = new XamlServiceProvider();
			Type? typeFromHandle2 = typeof(IXamlTypeResolver);
			XmlNamespaceResolver xmlNamespaceResolver = new XmlNamespaceResolver();
			xmlNamespaceResolver.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
			xmlNamespaceResolver.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
			xmlNamespaceResolver.Add("toolkit", "http://schemas.microsoft.com/dotnet/2022/maui/toolkit");
			xmlNamespaceResolver.Add("vm", "clr-namespace:Colibri.App.ViewModels.Popups");
			xmlNamespaceResolver.Add("controls", "clr-namespace:Colibri.App.Models.Controls");
			xamlServiceProvider7.Add(typeFromHandle2, new XamlTypeResolver(xmlNamespaceResolver, typeof(_003CInitializeComponent_003E_anonXamlCDataTemplate_0).Assembly));
			BindingBase binding = ((IMarkupExtension<BindingBase>)bindingExtension8).ProvideValue((IServiceProvider)xamlServiceProvider7);
			tapGestureRecognizer.SetBinding(TapGestureRecognizer.CommandProperty, binding);
			bindingExtension9.Path = ".";
			bindingExtension9.TypedBinding = new TypedBinding<PickerItem, PickerItem>((PickerItem P_0) => (P_0, true), null, null);
			bindingExtension9.TypedBinding.Mode = bindingExtension9.Mode;
			bindingExtension9.TypedBinding.Converter = bindingExtension9.Converter;
			bindingExtension9.TypedBinding.ConverterParameter = bindingExtension9.ConverterParameter;
			bindingExtension9.TypedBinding.StringFormat = bindingExtension9.StringFormat;
			bindingExtension9.TypedBinding.Source = bindingExtension9.Source;
			bindingExtension9.TypedBinding.UpdateSourceEventName = bindingExtension9.UpdateSourceEventName;
			bindingExtension9.TypedBinding.FallbackValue = bindingExtension9.FallbackValue;
			bindingExtension9.TypedBinding.TargetNullValue = bindingExtension9.TargetNullValue;
			BindingBase typedBinding8 = bindingExtension9.TypedBinding;
			tapGestureRecognizer.SetBinding(TapGestureRecognizer.CommandParameterProperty, typedBinding8);
			label2.GestureRecognizers.Add(tapGestureRecognizer);
			stackLayout2.Children.Add(label2);
			return stackLayout2;
		};
		stackLayout.SetValue(BindableLayout.ItemTemplateProperty, dataTemplate);
		grid.Children.Add(stackLayout);
		boxView2.SetValue(Grid.RowProperty, 3);
		dynamicResourceExtension4.Key = "Default40";
		XamlServiceProvider xamlServiceProvider4 = new XamlServiceProvider();
		xamlServiceProvider4.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(66, 13)));
		DynamicResource dynamicResource4 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension4).ProvideValue((IServiceProvider)xamlServiceProvider4);
		((IDynamicResourceHandler)boxView2).SetDynamicResource(BoxView.ColorProperty, dynamicResource4.Key);
		boxView2.SetValue(VisualElement.HeightRequestProperty, 1.0);
		boxView2.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Fill);
		grid.Children.Add(boxView2);
		button.SetValue(Grid.RowProperty, 4);
		bindingExtension5.Path = "CancelText";
		bindingExtension5.TypedBinding = new TypedBinding<PickerPopupViewModel, string>((PickerPopupViewModel P_0) => (P_0 != null) ? (P_0.CancelText, true) : default((string, bool)), (PickerPopupViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.CancelText = P_1;
			}
		}, new Tuple<Func<PickerPopupViewModel, object>, string>[1]
		{
			new Tuple<Func<PickerPopupViewModel, object>, string>((PickerPopupViewModel P_0) => P_0, "CancelText")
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
		button.SetBinding(Microsoft.Maui.Controls.Button.TextProperty, typedBinding5);
		dynamicResourceExtension5.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider5 = new XamlServiceProvider();
		xamlServiceProvider5.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(74, 13)));
		DynamicResource dynamicResource5 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension5).ProvideValue((IServiceProvider)xamlServiceProvider5);
		((IDynamicResourceHandler)button).SetDynamicResource(Microsoft.Maui.Controls.Button.TextColorProperty, dynamicResource5.Key);
		button.SetValue(Microsoft.Maui.Controls.Button.FontSizeProperty, 14.0);
		button.SetValue(Microsoft.Maui.Controls.Button.FontAttributesProperty, FontAttributes.Bold);
		button.SetValue(VisualElement.BackgroundColorProperty, Colors.Transparent);
		button.SetValue(Microsoft.Maui.Controls.Button.BorderWidthProperty, 0.0);
		button.SetValue(Microsoft.Maui.Controls.Button.CornerRadiusProperty, 0);
		button.SetValue(Microsoft.Maui.Controls.Button.PaddingProperty, new Thickness(16.0));
		button.SetValue(VisualElement.MinimumHeightRequestProperty, 44.0);
		bindingExtension6.Path = "CancelCommand";
		bindingExtension6.TypedBinding = new TypedBinding<PickerPopupViewModel, IAsyncRelayCommand>((PickerPopupViewModel P_0) => (P_0 != null) ? (P_0.CancelCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<PickerPopupViewModel, object>, string>[1]
		{
			new Tuple<Func<PickerPopupViewModel, object>, string>((PickerPopupViewModel P_0) => P_0, "CancelCommand")
		});
		bindingExtension6.TypedBinding.Mode = bindingExtension6.Mode;
		bindingExtension6.TypedBinding.Converter = bindingExtension6.Converter;
		bindingExtension6.TypedBinding.ConverterParameter = bindingExtension6.ConverterParameter;
		bindingExtension6.TypedBinding.StringFormat = bindingExtension6.StringFormat;
		bindingExtension6.TypedBinding.Source = bindingExtension6.Source;
		bindingExtension6.TypedBinding.UpdateSourceEventName = bindingExtension6.UpdateSourceEventName;
		bindingExtension6.TypedBinding.FallbackValue = bindingExtension6.FallbackValue;
		bindingExtension6.TypedBinding.TargetNullValue = bindingExtension6.TargetNullValue;
		BindingBase typedBinding6 = bindingExtension6.TypedBinding;
		button.SetBinding(Microsoft.Maui.Controls.Button.CommandProperty, typedBinding6);
		grid.Children.Add(button);
		verticalStackLayout.Children.Add(grid);
		pickerPopup.SetValue(ContentView.ContentProperty, verticalStackLayout);
	}
}
