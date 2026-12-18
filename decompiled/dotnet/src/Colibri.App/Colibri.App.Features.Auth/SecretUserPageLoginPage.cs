using System;
using System.CodeDom.Compiler;
using System.Diagnostics.CodeAnalysis;
using System.Reflection;
using Colibri.App.Controls;
using Colibri.App.Models.Enums;
using Colibri.App.ViewModels.Auth;
using CommunityToolkit.Maui.Converters;
using CommunityToolkit.Mvvm.Input;
using Microsoft.Maui;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Controls.Internals;
using Microsoft.Maui.Controls.Shapes;
using Microsoft.Maui.Controls.Xaml;
using Microsoft.Maui.Controls.Xaml.Internals;
using Microsoft.Maui.Converters;
using Microsoft.Maui.Graphics;

namespace Colibri.App.Features.Auth;

[XamlFilePath("Features/Auth/SecretUserPageLoginPage.xaml")]
public class SecretUserPageLoginPage : BasePage
{
	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Button buttonBack;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Entry SecretUserEntry;

	public SecretUserPageLoginPage(string email, bool saveLogin)
	{
		InitializeComponent();
		HideTabBar();
		HideNavBar();
		double heightRequest = buttonBack.HeightRequest;
		BindingContext = new SecretUserPageViewModel(Navigation, email, saveLogin, heightRequest);
		Loaded += Page_LoadedAsync;
	}

	private void Page_LoadedAsync(object sender, EventArgs e)
	{
		SecretUserEntry.Focus();
	}

	protected override bool OnBackButtonPressed()
	{
		return true;
	}

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	[MemberNotNull("buttonBack")]
	[MemberNotNull("SecretUserEntry")]
	private void InitializeComponent()
	{
		DynamicResourceExtension dynamicResourceExtension = new DynamicResourceExtension();
		InvertedBoolConverter invertedBoolConverter = new InvertedBoolConverter();
		EnumToBoolConverter enumToBoolConverter = new EnumToBoolConverter();
		ResourceDictionary resourceDictionary = new ResourceDictionary();
		string value = "\uf053";
		BindingExtension bindingExtension = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension2 = new DynamicResourceExtension();
		BindingExtension bindingExtension2 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension3 = new DynamicResourceExtension();
		Button button = new Button();
		BindingExtension bindingExtension3 = new BindingExtension();
		BindingExtension bindingExtension4 = new BindingExtension();
		Image image = new Image();
		DynamicResourceExtension dynamicResourceExtension4 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension5 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension6 = new DynamicResourceExtension();
		Label label = new Label();
		BindingExtension bindingExtension5 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension7 = new DynamicResourceExtension();
		Label label2 = new Label();
		DynamicResourceExtension dynamicResourceExtension8 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension9 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension10 = new DynamicResourceExtension();
		Span span = new Span();
		DynamicResourceExtension dynamicResourceExtension11 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension12 = new DynamicResourceExtension();
		Span span2 = new Span();
		FormattedString formattedString = new FormattedString();
		BindingExtension bindingExtension6 = new BindingExtension();
		TapGestureRecognizer tapGestureRecognizer = new TapGestureRecognizer();
		Label label3 = new Label();
		StaticResourceExtension staticResourceExtension = new StaticResourceExtension();
		LoginType loginType = LoginType.Password;
		BindingExtension bindingExtension7 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension13 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension14 = new DynamicResourceExtension();
		Label label4 = new Label();
		BindingExtension bindingExtension8 = new BindingExtension();
		StaticResourceExtension staticResourceExtension2 = new StaticResourceExtension();
		BindingExtension bindingExtension9 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension15 = new DynamicResourceExtension();
		Entry entry = new Entry();
		BindingExtension bindingExtension10 = new BindingExtension();
		BindingExtension bindingExtension11 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension16 = new DynamicResourceExtension();
		Button button2 = new Button();
		Grid grid = new Grid();
		DynamicResourceExtension dynamicResourceExtension17 = new DynamicResourceExtension();
		BindingExtension bindingExtension12 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension18 = new DynamicResourceExtension();
		Button button3 = new Button();
		DynamicResourceExtension dynamicResourceExtension19 = new DynamicResourceExtension();
		BindingExtension bindingExtension13 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension20 = new DynamicResourceExtension();
		Button button4 = new Button();
		VerticalStackLayout verticalStackLayout = new VerticalStackLayout();
		Grid grid2 = new Grid();
		StaticResourceExtension staticResourceExtension3 = new StaticResourceExtension();
		LoginType loginType2 = LoginType.Biometric;
		BindingExtension bindingExtension14 = new BindingExtension();
		BindingExtension bindingExtension15 = new BindingExtension();
		TapGestureRecognizer tapGestureRecognizer2 = new TapGestureRecognizer();
		Image image2 = new Image();
		DynamicResourceExtension dynamicResourceExtension21 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension22 = new DynamicResourceExtension();
		Label label5 = new Label();
		VerticalStackLayout verticalStackLayout2 = new VerticalStackLayout();
		DynamicResourceExtension dynamicResourceExtension23 = new DynamicResourceExtension();
		BindingExtension bindingExtension16 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension24 = new DynamicResourceExtension();
		Button button5 = new Button();
		Grid grid3 = new Grid();
		Grid grid4 = new Grid();
		Border border = new Border();
		BindingExtension bindingExtension17 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension25 = new DynamicResourceExtension();
		Label label6 = new Label();
		Grid grid5 = new Grid();
		CustomScrollView customScrollView = new CustomScrollView();
		Grid grid6 = new Grid();
		SecretUserPageLoginPage secretUserPageLoginPage;
		NameScope nameScope = (NameScope)(NameScope.GetNameScope(secretUserPageLoginPage = this) ?? new NameScope());
		NameScope.SetNameScope(secretUserPageLoginPage, nameScope);
		grid6.transientNamescope = nameScope;
		button.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("buttonBack", (object)button);
		if (button.StyleId == null)
		{
			button.StyleId = "buttonBack";
		}
		customScrollView.transientNamescope = nameScope;
		grid5.transientNamescope = nameScope;
		image.transientNamescope = nameScope;
		border.transientNamescope = nameScope;
		grid4.transientNamescope = nameScope;
		label.transientNamescope = nameScope;
		label2.transientNamescope = nameScope;
		label3.transientNamescope = nameScope;
		formattedString.transientNamescope = nameScope;
		span.transientNamescope = nameScope;
		span2.transientNamescope = nameScope;
		tapGestureRecognizer.transientNamescope = nameScope;
		grid2.transientNamescope = nameScope;
		grid.transientNamescope = nameScope;
		label4.transientNamescope = nameScope;
		entry.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("SecretUserEntry", (object)entry);
		if (entry.StyleId == null)
		{
			entry.StyleId = "SecretUserEntry";
		}
		button2.transientNamescope = nameScope;
		verticalStackLayout.transientNamescope = nameScope;
		button3.transientNamescope = nameScope;
		button4.transientNamescope = nameScope;
		grid3.transientNamescope = nameScope;
		verticalStackLayout2.transientNamescope = nameScope;
		tapGestureRecognizer2.transientNamescope = nameScope;
		image2.transientNamescope = nameScope;
		label5.transientNamescope = nameScope;
		button5.transientNamescope = nameScope;
		label6.transientNamescope = nameScope;
		buttonBack = button;
		SecretUserEntry = entry;
		secretUserPageLoginPage.Resources = resourceDictionary;
		ICommunityToolkitValueConverter value2 = ((IMarkupExtension<ICommunityToolkitValueConverter>)invertedBoolConverter).ProvideValue((IServiceProvider)null);
		resourceDictionary.Add("InvertedBoolConverter", value2);
		ICommunityToolkitValueConverter value3 = ((IMarkupExtension<ICommunityToolkitValueConverter>)enumToBoolConverter).ProvideValue((IServiceProvider)null);
		resourceDictionary.Add("EnumToBoolConverter", value3);
		dynamicResourceExtension.Key = "Background";
		XamlServiceProvider xamlServiceProvider = new XamlServiceProvider();
		xamlServiceProvider.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(10, 5)));
		DynamicResource dynamicResource = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension).ProvideValue((IServiceProvider)xamlServiceProvider);
		((IDynamicResourceHandler)secretUserPageLoginPage).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource.Key);
		secretUserPageLoginPage.Resources = resourceDictionary;
		grid6.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star)));
		grid6.SetValue(Microsoft.Maui.Controls.Layout.PaddingProperty, new Thickness(0.0));
		button.SetValue(Grid.RowProperty, 0);
		button.SetValue(Button.TextProperty, value);
		bindingExtension.Path = "OnBackCustomButtonCommand";
		bindingExtension.TypedBinding = new TypedBinding<SecretUserPageViewModel, IAsyncRelayCommand>((SecretUserPageViewModel P_0) => (P_0 != null) ? (P_0.OnBackCustomButtonCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<SecretUserPageViewModel, object>, string>[1]
		{
			new Tuple<Func<SecretUserPageViewModel, object>, string>((SecretUserPageViewModel P_0) => P_0, "OnBackCustomButtonCommand")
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
		button.SetBinding(Button.CommandProperty, typedBinding);
		dynamicResourceExtension2.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider2 = new XamlServiceProvider();
		xamlServiceProvider2.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(28, 13)));
		DynamicResource dynamicResource2 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension2).ProvideValue((IServiceProvider)xamlServiceProvider2);
		((IDynamicResourceHandler)button).SetDynamicResource(Button.TextColorProperty, dynamicResource2.Key);
		button.SetValue(Button.FontFamilyProperty, "FASolid");
		button.SetValue(Button.FontAutoScalingEnabledProperty, false);
		button.SetValue(Button.FontSizeProperty, 24.0);
		bindingExtension2.Path = "IsVisibleLoginBack";
		bindingExtension2.TypedBinding = new TypedBinding<SecretUserPageViewModel, bool>((SecretUserPageViewModel P_0) => (P_0 != null) ? (P_0.IsVisibleLoginBack, true) : default((bool, bool)), (SecretUserPageViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.IsVisibleLoginBack = P_1;
			}
		}, new Tuple<Func<SecretUserPageViewModel, object>, string>[1]
		{
			new Tuple<Func<SecretUserPageViewModel, object>, string>((SecretUserPageViewModel P_0) => P_0, "IsVisibleLoginBack")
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
		button.SetBinding(VisualElement.IsVisibleProperty, typedBinding2);
		button.SetValue(VisualElement.HeightRequestProperty, 45.0);
		dynamicResourceExtension3.Key = "Background";
		XamlServiceProvider xamlServiceProvider3 = new XamlServiceProvider();
		xamlServiceProvider3.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(34, 13)));
		DynamicResource dynamicResource3 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension3).ProvideValue((IServiceProvider)xamlServiceProvider3);
		((IDynamicResourceHandler)button).SetDynamicResource(VisualElement.BackgroundProperty, dynamicResource3.Key);
		button.SetValue(View.MarginProperty, new Thickness(10.0, 0.0, 0.0, 0.0));
		button.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		button.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Start);
		grid6.Children.Add(button);
		customScrollView.SetValue(Grid.RowProperty, 1);
		customScrollView.SetValue(ScrollView.PaddingProperty, new Thickness(18.0));
		bindingExtension3.Path = "ThicknessScroll";
		bindingExtension3.TypedBinding = new TypedBinding<SecretUserPageViewModel, Thickness>((SecretUserPageViewModel P_0) => (P_0 != null) ? (P_0.ThicknessScroll, true) : default((Thickness, bool)), (SecretUserPageViewModel P_0, Thickness P_1) =>
		{
			if (P_0 != null)
			{
				P_0.ThicknessScroll = P_1;
			}
		}, new Tuple<Func<SecretUserPageViewModel, object>, string>[1]
		{
			new Tuple<Func<SecretUserPageViewModel, object>, string>((SecretUserPageViewModel P_0) => P_0, "ThicknessScroll")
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
		grid5.SetBinding(View.MarginProperty, typedBinding3);
		grid5.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star), new RowDefinition(GridLength.Auto)));
		image.SetValue(Grid.RowProperty, 0);
		bindingExtension4.Path = "ImageLogo";
		bindingExtension4.TypedBinding = new TypedBinding<SecretUserPageViewModel, string>((SecretUserPageViewModel P_0) => (P_0 != null) ? (P_0.ImageLogo, true) : default((string, bool)), (SecretUserPageViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.ImageLogo = P_1;
			}
		}, new Tuple<Func<SecretUserPageViewModel, object>, string>[1]
		{
			new Tuple<Func<SecretUserPageViewModel, object>, string>((SecretUserPageViewModel P_0) => P_0, "ImageLogo")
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
		image.SetBinding(Image.SourceProperty, typedBinding4);
		image.SetValue(VisualElement.HeightRequestProperty, 70.0);
		image.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		image.SetValue(View.VerticalOptionsProperty, LayoutOptions.Start);
		image.SetValue(SemanticProperties.DescriptionProperty, "Login");
		image.SetValue(Element.AutomationIdProperty, "Logo-Login");
		grid5.Children.Add(image);
		border.SetValue(Grid.RowProperty, 1);
		dynamicResourceExtension4.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider4 = new XamlServiceProvider();
		xamlServiceProvider4.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(62, 21)));
		DynamicResource dynamicResource4 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension4).ProvideValue((IServiceProvider)xamlServiceProvider4);
		((IDynamicResourceHandler)border).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource4.Key);
		border.SetValue(Border.StrokeShapeProperty, new RoundRectangle
		{
			CornerRadius = new CornerRadius(8.0, 8.0, 8.0, 8.0)
		});
		border.SetValue(View.MarginProperty, new Thickness(0.0, 40.0, 0.0, 20.0));
		border.SetValue(Border.PaddingProperty, new Thickness(18.0));
		grid4.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star)));
		label.SetValue(Grid.RowProperty, 0);
		dynamicResourceExtension5.Key = "LBTSS";
		XamlServiceProvider xamlServiceProvider5 = new XamlServiceProvider();
		xamlServiceProvider5.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(70, 29)));
		DynamicResource dynamicResource5 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension5).ProvideValue((IServiceProvider)xamlServiceProvider5);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextProperty, dynamicResource5.Key);
		dynamicResourceExtension6.Key = "Default80";
		XamlServiceProvider xamlServiceProvider6 = new XamlServiceProvider();
		xamlServiceProvider6.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(71, 29)));
		DynamicResource dynamicResource6 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension6).ProvideValue((IServiceProvider)xamlServiceProvider6);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextColorProperty, dynamicResource6.Key);
		label.SetValue(Label.FontSizeProperty, 22.0);
		label.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label.SetValue(View.MarginProperty, new Thickness(0.0, 20.0));
		label.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
		label.SetValue(Element.AutomationIdProperty, "LblSignInPassword-Login");
		grid4.Children.Add(label);
		label2.SetValue(Grid.RowProperty, 1);
		bindingExtension5.Path = "EmailMasked";
		bindingExtension5.TypedBinding = new TypedBinding<SecretUserPageViewModel, string>((SecretUserPageViewModel P_0) => (P_0 != null) ? (P_0.EmailMasked, true) : default((string, bool)), (SecretUserPageViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.EmailMasked = P_1;
			}
		}, new Tuple<Func<SecretUserPageViewModel, object>, string>[1]
		{
			new Tuple<Func<SecretUserPageViewModel, object>, string>((SecretUserPageViewModel P_0) => P_0, "EmailMasked")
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
		label2.SetBinding(Label.TextProperty, typedBinding5);
		label2.SetValue(Label.FontSizeProperty, 18.0);
		dynamicResourceExtension7.Key = "Default80";
		XamlServiceProvider xamlServiceProvider7 = new XamlServiceProvider();
		xamlServiceProvider7.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(82, 29)));
		DynamicResource dynamicResource7 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension7).ProvideValue((IServiceProvider)xamlServiceProvider7);
		((IDynamicResourceHandler)label2).SetDynamicResource(Label.TextColorProperty, dynamicResource7.Key);
		label2.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label2.SetValue(View.MarginProperty, new Thickness(0.0, 10.0, 0.0, 5.0));
		label2.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Center);
		label2.SetValue(Element.AutomationIdProperty, "LblInfoUser-Login");
		grid4.Children.Add(label2);
		label3.SetValue(Grid.RowProperty, 2);
		dynamicResourceExtension8.Key = "LBTQY";
		XamlServiceProvider xamlServiceProvider8 = new XamlServiceProvider();
		xamlServiceProvider8.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(90, 29)));
		DynamicResource dynamicResource8 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension8).ProvideValue((IServiceProvider)xamlServiceProvider8);
		((IDynamicResourceHandler)label3).SetDynamicResource(Label.TextProperty, dynamicResource8.Key);
		label3.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Center);
		label3.SetValue(Element.AutomationIdProperty, "LblNotYou-Login");
		dynamicResourceExtension9.Key = "LBTQY";
		XamlServiceProvider xamlServiceProvider9 = new XamlServiceProvider();
		xamlServiceProvider9.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(95, 43)));
		DynamicResource dynamicResource9 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension9).ProvideValue((IServiceProvider)xamlServiceProvider9);
		((IDynamicResourceHandler)span).SetDynamicResource(Span.TextProperty, dynamicResource9.Key);
		span.SetValue(Span.FontSizeProperty, 12.0);
		dynamicResourceExtension10.Key = "Default60";
		XamlServiceProvider xamlServiceProvider10 = new XamlServiceProvider();
		xamlServiceProvider10.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(97, 45)));
		DynamicResource dynamicResource10 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension10).ProvideValue((IServiceProvider)xamlServiceProvider10);
		((IDynamicResourceHandler)span).SetDynamicResource(Span.TextColorProperty, dynamicResource10.Key);
		formattedString.Spans.Add(span);
		dynamicResourceExtension11.Key = "LLTCU";
		XamlServiceProvider xamlServiceProvider11 = new XamlServiceProvider();
		xamlServiceProvider11.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(98, 43)));
		DynamicResource dynamicResource11 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension11).ProvideValue((IServiceProvider)xamlServiceProvider11);
		((IDynamicResourceHandler)span2).SetDynamicResource(Span.TextProperty, dynamicResource11.Key);
		span2.SetValue(Span.FontSizeProperty, 12.0);
		span2.SetValue(Span.FontAttributesProperty, FontAttributes.Bold);
		span2.SetValue(Span.TextDecorationsProperty, TextDecorations.Underline);
		dynamicResourceExtension12.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider12 = new XamlServiceProvider();
		xamlServiceProvider12.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(102, 45)));
		DynamicResource dynamicResource12 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension12).ProvideValue((IServiceProvider)xamlServiceProvider12);
		((IDynamicResourceHandler)span2).SetDynamicResource(Span.TextColorProperty, dynamicResource12.Key);
		formattedString.Spans.Add(span2);
		label3.SetValue(Label.FormattedTextProperty, formattedString);
		bindingExtension6.Path = "BackEmailPageCommand";
		bindingExtension6.TypedBinding = new TypedBinding<SecretUserPageViewModel, IAsyncRelayCommand>((SecretUserPageViewModel P_0) => (P_0 != null) ? (P_0.BackEmailPageCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<SecretUserPageViewModel, object>, string>[1]
		{
			new Tuple<Func<SecretUserPageViewModel, object>, string>((SecretUserPageViewModel P_0) => P_0, "BackEmailPageCommand")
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
		tapGestureRecognizer.SetBinding(TapGestureRecognizer.CommandProperty, typedBinding6);
		label3.GestureRecognizers.Add(tapGestureRecognizer);
		grid4.Children.Add(label3);
		grid2.SetValue(Grid.RowProperty, 3);
		grid2.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star)));
		staticResourceExtension.Key = "EnumToBoolConverter";
		StaticResourceExtension staticResourceExtension4 = new StaticResourceExtension
		{
			Key = "EnumToBoolConverter"
		};
		XamlServiceProvider xamlServiceProvider13 = new XamlServiceProvider();
		Type? typeFromHandle = typeof(IProvideValueTarget);
		object[] array = new object[0 + 8];
		array[0] = bindingExtension7;
		array[1] = grid2;
		array[2] = grid4;
		array[3] = border;
		array[4] = grid5;
		array[5] = customScrollView;
		array[6] = grid6;
		array[7] = secretUserPageLoginPage;
		object service;
		xamlServiceProvider13.Add(typeFromHandle, service = new SimpleValueTargetProvider(array, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[9] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, secretUserPageLoginPage));
		xamlServiceProvider13.Add(typeof(IReferenceProvider), service);
		xamlServiceProvider13.Add(typeof(IRootObjectProvider), service);
		xamlServiceProvider13.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(113, 29)));
		object converter = staticResourceExtension4.ProvideValue(xamlServiceProvider13);
		bindingExtension7.Converter = (IValueConverter)converter;
		bindingExtension7.ConverterParameter = loginType;
		bindingExtension7.Path = "LogInType";
		bindingExtension7.TypedBinding = new TypedBinding<SecretUserPageViewModel, LoginType>((SecretUserPageViewModel P_0) => (P_0 != null) ? (P_0.LogInType, true) : default((LoginType, bool)), (SecretUserPageViewModel P_0, LoginType P_1) =>
		{
			if (P_0 != null)
			{
				P_0.LogInType = P_1;
			}
		}, new Tuple<Func<SecretUserPageViewModel, object>, string>[1]
		{
			new Tuple<Func<SecretUserPageViewModel, object>, string>((SecretUserPageViewModel P_0) => P_0, "LogInType")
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
		grid2.SetBinding(VisualElement.IsVisibleProperty, typedBinding7);
		grid.SetValue(Grid.RowProperty, 0);
		grid.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Star), new ColumnDefinition(GridLength.Auto)));
		grid.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Star), new RowDefinition(GridLength.Star)));
		grid.SetValue(View.MarginProperty, new Thickness(0.0, 40.0, 0.0, 0.0));
		label4.SetValue(Grid.ColumnSpanProperty, 2);
		label4.SetValue(Grid.RowProperty, 0);
		dynamicResourceExtension13.Key = "LBTEP";
		XamlServiceProvider xamlServiceProvider14 = new XamlServiceProvider();
		xamlServiceProvider14.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(123, 37)));
		DynamicResource dynamicResource13 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension13).ProvideValue((IServiceProvider)xamlServiceProvider14);
		((IDynamicResourceHandler)label4).SetDynamicResource(Label.TextProperty, dynamicResource13.Key);
		label4.SetValue(Label.FontSizeProperty, 16.0);
		label4.SetValue(Label.FontFamilyProperty, "Roboto-Regular");
		label4.SetValue(Label.FontAttributesProperty, FontAttributes.None);
		label4.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
		dynamicResourceExtension14.Key = "Default60";
		XamlServiceProvider xamlServiceProvider15 = new XamlServiceProvider();
		xamlServiceProvider15.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(128, 37)));
		DynamicResource dynamicResource14 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension14).ProvideValue((IServiceProvider)xamlServiceProvider15);
		((IDynamicResourceHandler)label4).SetDynamicResource(Label.TextColorProperty, dynamicResource14.Key);
		label4.SetValue(View.MarginProperty, new Thickness(0.0));
		label4.SetValue(Element.AutomationIdProperty, "LblHeader-Login");
		grid.Children.Add(label4);
		entry.SetValue(Grid.ColumnProperty, 0);
		entry.SetValue(Grid.RowProperty, 1);
		bindingExtension8.Path = "SecretUser";
		bindingExtension8.TypedBinding = new TypedBinding<SecretUserPageViewModel, string>((SecretUserPageViewModel P_0) => (P_0 != null) ? (P_0.SecretUser, true) : default((string, bool)), (SecretUserPageViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.SecretUser = P_1;
			}
		}, new Tuple<Func<SecretUserPageViewModel, object>, string>[1]
		{
			new Tuple<Func<SecretUserPageViewModel, object>, string>((SecretUserPageViewModel P_0) => P_0, "SecretUser")
		});
		bindingExtension8.TypedBinding.Mode = bindingExtension8.Mode;
		bindingExtension8.TypedBinding.Converter = bindingExtension8.Converter;
		bindingExtension8.TypedBinding.ConverterParameter = bindingExtension8.ConverterParameter;
		bindingExtension8.TypedBinding.StringFormat = bindingExtension8.StringFormat;
		bindingExtension8.TypedBinding.Source = bindingExtension8.Source;
		bindingExtension8.TypedBinding.UpdateSourceEventName = bindingExtension8.UpdateSourceEventName;
		bindingExtension8.TypedBinding.FallbackValue = bindingExtension8.FallbackValue;
		bindingExtension8.TypedBinding.TargetNullValue = bindingExtension8.TargetNullValue;
		BindingBase typedBinding8 = bindingExtension8.TypedBinding;
		entry.SetBinding(Entry.TextProperty, typedBinding8);
		staticResourceExtension2.Key = "InvertedBoolConverter";
		StaticResourceExtension staticResourceExtension5 = new StaticResourceExtension
		{
			Key = "InvertedBoolConverter"
		};
		XamlServiceProvider xamlServiceProvider16 = new XamlServiceProvider();
		Type? typeFromHandle2 = typeof(IProvideValueTarget);
		object[] array2 = new object[0 + 10];
		array2[0] = bindingExtension9;
		array2[1] = entry;
		array2[2] = grid;
		array2[3] = grid2;
		array2[4] = grid4;
		array2[5] = border;
		array2[6] = grid5;
		array2[7] = customScrollView;
		array2[8] = grid6;
		array2[9] = secretUserPageLoginPage;
		object service2;
		xamlServiceProvider16.Add(typeFromHandle2, service2 = new SimpleValueTargetProvider(array2, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[11]
		{
			nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope,
			nameScope
		}, secretUserPageLoginPage));
		xamlServiceProvider16.Add(typeof(IReferenceProvider), service2);
		xamlServiceProvider16.Add(typeof(IRootObjectProvider), service2);
		xamlServiceProvider16.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(136, 37)));
		object converter2 = staticResourceExtension5.ProvideValue(xamlServiceProvider16);
		bindingExtension9.Converter = (IValueConverter)converter2;
		bindingExtension9.Path = "IsVisibleShowSecretUser";
		bindingExtension9.TypedBinding = new TypedBinding<SecretUserPageViewModel, bool>((SecretUserPageViewModel P_0) => (P_0 != null) ? (P_0.IsVisibleShowSecretUser, true) : default((bool, bool)), (SecretUserPageViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.IsVisibleShowSecretUser = P_1;
			}
		}, new Tuple<Func<SecretUserPageViewModel, object>, string>[1]
		{
			new Tuple<Func<SecretUserPageViewModel, object>, string>((SecretUserPageViewModel P_0) => P_0, "IsVisibleShowSecretUser")
		});
		bindingExtension9.TypedBinding.Mode = bindingExtension9.Mode;
		bindingExtension9.TypedBinding.Converter = bindingExtension9.Converter;
		bindingExtension9.TypedBinding.ConverterParameter = bindingExtension9.ConverterParameter;
		bindingExtension9.TypedBinding.StringFormat = bindingExtension9.StringFormat;
		bindingExtension9.TypedBinding.Source = bindingExtension9.Source;
		bindingExtension9.TypedBinding.UpdateSourceEventName = bindingExtension9.UpdateSourceEventName;
		bindingExtension9.TypedBinding.FallbackValue = bindingExtension9.FallbackValue;
		bindingExtension9.TypedBinding.TargetNullValue = bindingExtension9.TargetNullValue;
		BindingBase typedBinding9 = bindingExtension9.TypedBinding;
		entry.SetBinding(Entry.IsPasswordProperty, typedBinding9);
		entry.SetValue(Entry.KeyboardProperty, new KeyboardTypeConverter().ConvertFromInvariantString("Default"));
		dynamicResourceExtension15.Key = "PHTP";
		XamlServiceProvider xamlServiceProvider17 = new XamlServiceProvider();
		xamlServiceProvider17.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(138, 37)));
		DynamicResource dynamicResource15 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension15).ProvideValue((IServiceProvider)xamlServiceProvider17);
		((IDynamicResourceHandler)entry).SetDynamicResource(Entry.PlaceholderProperty, dynamicResource15.Key);
		entry.SetValue(View.MarginProperty, new Thickness(0.0));
		entry.SetValue(Element.AutomationIdProperty, "EntryPassword-Login");
		grid.Children.Add(entry);
		button2.SetValue(Grid.ColumnProperty, 1);
		button2.SetValue(Grid.RowProperty, 1);
		button2.SetValue(VisualElement.BackgroundProperty, Brush.Transparent);
		bindingExtension10.Path = "IconShowSecret";
		bindingExtension10.TypedBinding = new TypedBinding<SecretUserPageViewModel, string>((SecretUserPageViewModel P_0) => (P_0 != null) ? (P_0.IconShowSecret, true) : default((string, bool)), (SecretUserPageViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.IconShowSecret = P_1;
			}
		}, new Tuple<Func<SecretUserPageViewModel, object>, string>[1]
		{
			new Tuple<Func<SecretUserPageViewModel, object>, string>((SecretUserPageViewModel P_0) => P_0, "IconShowSecret")
		});
		bindingExtension10.TypedBinding.Mode = bindingExtension10.Mode;
		bindingExtension10.TypedBinding.Converter = bindingExtension10.Converter;
		bindingExtension10.TypedBinding.ConverterParameter = bindingExtension10.ConverterParameter;
		bindingExtension10.TypedBinding.StringFormat = bindingExtension10.StringFormat;
		bindingExtension10.TypedBinding.Source = bindingExtension10.Source;
		bindingExtension10.TypedBinding.UpdateSourceEventName = bindingExtension10.UpdateSourceEventName;
		bindingExtension10.TypedBinding.FallbackValue = bindingExtension10.FallbackValue;
		bindingExtension10.TypedBinding.TargetNullValue = bindingExtension10.TargetNullValue;
		BindingBase typedBinding10 = bindingExtension10.TypedBinding;
		button2.SetBinding(Button.TextProperty, typedBinding10);
		bindingExtension11.Path = "ShowSecretUserCommand";
		bindingExtension11.TypedBinding = new TypedBinding<SecretUserPageViewModel, IRelayCommand>((SecretUserPageViewModel P_0) => (P_0 != null) ? (P_0.ShowSecretUserCommand, true) : default((IRelayCommand, bool)), null, new Tuple<Func<SecretUserPageViewModel, object>, string>[1]
		{
			new Tuple<Func<SecretUserPageViewModel, object>, string>((SecretUserPageViewModel P_0) => P_0, "ShowSecretUserCommand")
		});
		bindingExtension11.TypedBinding.Mode = bindingExtension11.Mode;
		bindingExtension11.TypedBinding.Converter = bindingExtension11.Converter;
		bindingExtension11.TypedBinding.ConverterParameter = bindingExtension11.ConverterParameter;
		bindingExtension11.TypedBinding.StringFormat = bindingExtension11.StringFormat;
		bindingExtension11.TypedBinding.Source = bindingExtension11.Source;
		bindingExtension11.TypedBinding.UpdateSourceEventName = bindingExtension11.UpdateSourceEventName;
		bindingExtension11.TypedBinding.FallbackValue = bindingExtension11.FallbackValue;
		bindingExtension11.TypedBinding.TargetNullValue = bindingExtension11.TargetNullValue;
		BindingBase typedBinding11 = bindingExtension11.TypedBinding;
		button2.SetBinding(Button.CommandProperty, typedBinding11);
		dynamicResourceExtension16.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider18 = new XamlServiceProvider();
		xamlServiceProvider18.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(147, 37)));
		DynamicResource dynamicResource16 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension16).ProvideValue((IServiceProvider)xamlServiceProvider18);
		((IDynamicResourceHandler)button2).SetDynamicResource(Button.TextColorProperty, dynamicResource16.Key);
		button2.SetValue(Button.FontSizeProperty, 18.0);
		button2.SetValue(View.MarginProperty, new Thickness(0.0));
		button2.SetValue(Button.PaddingProperty, new Thickness(0.0));
		button2.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		button2.SetValue(View.HorizontalOptionsProperty, LayoutOptions.End);
		button2.SetValue(Button.FontAutoScalingEnabledProperty, false);
		button2.SetValue(Button.FontFamilyProperty, "FALight");
		button2.SetValue(Element.AutomationIdProperty, "BtnShowPassword-Login");
		grid.Children.Add(button2);
		grid2.Children.Add(grid);
		verticalStackLayout.SetValue(Grid.RowProperty, 1);
		verticalStackLayout.SetValue(View.VerticalOptionsProperty, LayoutOptions.End);
		dynamicResourceExtension17.Key = "BNTSS";
		XamlServiceProvider xamlServiceProvider19 = new XamlServiceProvider();
		xamlServiceProvider19.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(162, 37)));
		DynamicResource dynamicResource17 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension17).ProvideValue((IServiceProvider)xamlServiceProvider19);
		((IDynamicResourceHandler)button3).SetDynamicResource(Button.TextProperty, dynamicResource17.Key);
		bindingExtension12.Path = "ContinueCommand";
		bindingExtension12.TypedBinding = new TypedBinding<SecretUserPageViewModel, IAsyncRelayCommand>((SecretUserPageViewModel P_0) => (P_0 != null) ? (P_0.ContinueCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<SecretUserPageViewModel, object>, string>[1]
		{
			new Tuple<Func<SecretUserPageViewModel, object>, string>((SecretUserPageViewModel P_0) => P_0, "ContinueCommand")
		});
		bindingExtension12.TypedBinding.Mode = bindingExtension12.Mode;
		bindingExtension12.TypedBinding.Converter = bindingExtension12.Converter;
		bindingExtension12.TypedBinding.ConverterParameter = bindingExtension12.ConverterParameter;
		bindingExtension12.TypedBinding.StringFormat = bindingExtension12.StringFormat;
		bindingExtension12.TypedBinding.Source = bindingExtension12.Source;
		bindingExtension12.TypedBinding.UpdateSourceEventName = bindingExtension12.UpdateSourceEventName;
		bindingExtension12.TypedBinding.FallbackValue = bindingExtension12.FallbackValue;
		bindingExtension12.TypedBinding.TargetNullValue = bindingExtension12.TargetNullValue;
		BindingBase typedBinding12 = bindingExtension12.TypedBinding;
		button3.SetBinding(Button.CommandProperty, typedBinding12);
		dynamicResourceExtension18.Key = "PrimaryButtonStyle";
		XamlServiceProvider xamlServiceProvider20 = new XamlServiceProvider();
		xamlServiceProvider20.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(164, 37)));
		DynamicResource dynamicResource18 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension18).ProvideValue((IServiceProvider)xamlServiceProvider20);
		((IDynamicResourceHandler)button3).SetDynamicResource(VisualElement.StyleProperty, dynamicResource18.Key);
		button3.SetValue(View.MarginProperty, new Thickness(0.0, 40.0, 0.0, 0.0));
		button3.SetValue(Element.AutomationIdProperty, "BtnLogIn-Login");
		verticalStackLayout.Children.Add(button3);
		dynamicResourceExtension19.Key = "LBL_US_RECOVER";
		XamlServiceProvider xamlServiceProvider21 = new XamlServiceProvider();
		xamlServiceProvider21.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(169, 37)));
		DynamicResource dynamicResource19 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension19).ProvideValue((IServiceProvider)xamlServiceProvider21);
		((IDynamicResourceHandler)button4).SetDynamicResource(Button.TextProperty, dynamicResource19.Key);
		bindingExtension13.Path = "RecoverPasswordCommand";
		bindingExtension13.TypedBinding = new TypedBinding<SecretUserPageViewModel, IAsyncRelayCommand>((SecretUserPageViewModel P_0) => (P_0 != null) ? (P_0.RecoverPasswordCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<SecretUserPageViewModel, object>, string>[1]
		{
			new Tuple<Func<SecretUserPageViewModel, object>, string>((SecretUserPageViewModel P_0) => P_0, "RecoverPasswordCommand")
		});
		bindingExtension13.TypedBinding.Mode = bindingExtension13.Mode;
		bindingExtension13.TypedBinding.Converter = bindingExtension13.Converter;
		bindingExtension13.TypedBinding.ConverterParameter = bindingExtension13.ConverterParameter;
		bindingExtension13.TypedBinding.StringFormat = bindingExtension13.StringFormat;
		bindingExtension13.TypedBinding.Source = bindingExtension13.Source;
		bindingExtension13.TypedBinding.UpdateSourceEventName = bindingExtension13.UpdateSourceEventName;
		bindingExtension13.TypedBinding.FallbackValue = bindingExtension13.FallbackValue;
		bindingExtension13.TypedBinding.TargetNullValue = bindingExtension13.TargetNullValue;
		BindingBase typedBinding13 = bindingExtension13.TypedBinding;
		button4.SetBinding(Button.CommandProperty, typedBinding13);
		dynamicResourceExtension20.Key = "PrimaryOutlineButtonStyle";
		XamlServiceProvider xamlServiceProvider22 = new XamlServiceProvider();
		xamlServiceProvider22.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(171, 37)));
		DynamicResource dynamicResource20 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension20).ProvideValue((IServiceProvider)xamlServiceProvider22);
		((IDynamicResourceHandler)button4).SetDynamicResource(VisualElement.StyleProperty, dynamicResource20.Key);
		button4.SetValue(View.MarginProperty, new Thickness(0.0, 20.0, 0.0, 0.0));
		button4.SetValue(View.VerticalOptionsProperty, LayoutOptions.End);
		button4.SetValue(Element.AutomationIdProperty, "BtnRecoverPassword-Login");
		verticalStackLayout.Children.Add(button4);
		grid2.Children.Add(verticalStackLayout);
		grid4.Children.Add(grid2);
		grid3.SetValue(Grid.RowProperty, 3);
		grid3.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star)));
		staticResourceExtension3.Key = "EnumToBoolConverter";
		StaticResourceExtension staticResourceExtension6 = new StaticResourceExtension
		{
			Key = "EnumToBoolConverter"
		};
		XamlServiceProvider xamlServiceProvider23 = new XamlServiceProvider();
		Type? typeFromHandle3 = typeof(IProvideValueTarget);
		object[] array3 = new object[0 + 8];
		array3[0] = bindingExtension14;
		array3[1] = grid3;
		array3[2] = grid4;
		array3[3] = border;
		array3[4] = grid5;
		array3[5] = customScrollView;
		array3[6] = grid6;
		array3[7] = secretUserPageLoginPage;
		object service3;
		xamlServiceProvider23.Add(typeFromHandle3, service3 = new SimpleValueTargetProvider(array3, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[9] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, secretUserPageLoginPage));
		xamlServiceProvider23.Add(typeof(IReferenceProvider), service3);
		xamlServiceProvider23.Add(typeof(IRootObjectProvider), service3);
		xamlServiceProvider23.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(181, 29)));
		object converter3 = staticResourceExtension6.ProvideValue(xamlServiceProvider23);
		bindingExtension14.Converter = (IValueConverter)converter3;
		bindingExtension14.ConverterParameter = loginType2;
		bindingExtension14.Path = "LogInType";
		bindingExtension14.TypedBinding = new TypedBinding<SecretUserPageViewModel, LoginType>((SecretUserPageViewModel P_0) => (P_0 != null) ? (P_0.LogInType, true) : default((LoginType, bool)), (SecretUserPageViewModel P_0, LoginType P_1) =>
		{
			if (P_0 != null)
			{
				P_0.LogInType = P_1;
			}
		}, new Tuple<Func<SecretUserPageViewModel, object>, string>[1]
		{
			new Tuple<Func<SecretUserPageViewModel, object>, string>((SecretUserPageViewModel P_0) => P_0, "LogInType")
		});
		bindingExtension14.TypedBinding.Mode = bindingExtension14.Mode;
		bindingExtension14.TypedBinding.Converter = bindingExtension14.Converter;
		bindingExtension14.TypedBinding.ConverterParameter = bindingExtension14.ConverterParameter;
		bindingExtension14.TypedBinding.StringFormat = bindingExtension14.StringFormat;
		bindingExtension14.TypedBinding.Source = bindingExtension14.Source;
		bindingExtension14.TypedBinding.UpdateSourceEventName = bindingExtension14.UpdateSourceEventName;
		bindingExtension14.TypedBinding.FallbackValue = bindingExtension14.FallbackValue;
		bindingExtension14.TypedBinding.TargetNullValue = bindingExtension14.TargetNullValue;
		BindingBase typedBinding14 = bindingExtension14.TypedBinding;
		grid3.SetBinding(VisualElement.IsVisibleProperty, typedBinding14);
		verticalStackLayout2.SetValue(Grid.RowProperty, 0);
		verticalStackLayout2.SetValue(View.MarginProperty, new Thickness(0.0, 40.0));
		verticalStackLayout2.SetValue(View.VerticalOptionsProperty, LayoutOptions.End);
		verticalStackLayout2.SetValue(StackBase.SpacingProperty, 10.0);
		bindingExtension15.Path = "LoginWithBiometricCommand";
		bindingExtension15.TypedBinding = new TypedBinding<SecretUserPageViewModel, IAsyncRelayCommand>((SecretUserPageViewModel P_0) => (P_0 != null) ? (P_0.LoginWithBiometricCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<SecretUserPageViewModel, object>, string>[1]
		{
			new Tuple<Func<SecretUserPageViewModel, object>, string>((SecretUserPageViewModel P_0) => P_0, "LoginWithBiometricCommand")
		});
		bindingExtension15.TypedBinding.Mode = bindingExtension15.Mode;
		bindingExtension15.TypedBinding.Converter = bindingExtension15.Converter;
		bindingExtension15.TypedBinding.ConverterParameter = bindingExtension15.ConverterParameter;
		bindingExtension15.TypedBinding.StringFormat = bindingExtension15.StringFormat;
		bindingExtension15.TypedBinding.Source = bindingExtension15.Source;
		bindingExtension15.TypedBinding.UpdateSourceEventName = bindingExtension15.UpdateSourceEventName;
		bindingExtension15.TypedBinding.FallbackValue = bindingExtension15.FallbackValue;
		bindingExtension15.TypedBinding.TargetNullValue = bindingExtension15.TargetNullValue;
		BindingBase typedBinding15 = bindingExtension15.TypedBinding;
		tapGestureRecognizer2.SetBinding(TapGestureRecognizer.CommandProperty, typedBinding15);
		verticalStackLayout2.GestureRecognizers.Add(tapGestureRecognizer2);
		image2.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		image2.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		image2.SetValue(VisualElement.BackgroundColorProperty, Colors.Transparent);
		image2.SetValue(VisualElement.HeightRequestProperty, 60.0);
		image2.SetValue(Image.SourceProperty, ImageSource.FromFile("img_biometric"));
		image2.SetValue(Element.AutomationIdProperty, "BtnLoginBiometric-Login");
		verticalStackLayout2.Children.Add(image2);
		dynamicResourceExtension21.Key = "LBTSS";
		XamlServiceProvider xamlServiceProvider24 = new XamlServiceProvider();
		xamlServiceProvider24.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(198, 37)));
		DynamicResource dynamicResource21 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension21).ProvideValue((IServiceProvider)xamlServiceProvider24);
		((IDynamicResourceHandler)label5).SetDynamicResource(Label.TextProperty, dynamicResource21.Key);
		label5.SetValue(Label.FontSizeProperty, 18.0);
		label5.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Center);
		dynamicResourceExtension22.Key = "Default80";
		XamlServiceProvider xamlServiceProvider25 = new XamlServiceProvider();
		xamlServiceProvider25.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(201, 37)));
		DynamicResource dynamicResource22 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension22).ProvideValue((IServiceProvider)xamlServiceProvider25);
		((IDynamicResourceHandler)label5).SetDynamicResource(Label.TextColorProperty, dynamicResource22.Key);
		label5.SetValue(Element.AutomationIdProperty, "LblLoginBiometric-Login");
		verticalStackLayout2.Children.Add(label5);
		grid3.Children.Add(verticalStackLayout2);
		button5.SetValue(Grid.RowProperty, 2);
		dynamicResourceExtension23.Key = "LBL_US_INWITHPWD";
		XamlServiceProvider xamlServiceProvider26 = new XamlServiceProvider();
		xamlServiceProvider26.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(210, 33)));
		DynamicResource dynamicResource23 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension23).ProvideValue((IServiceProvider)xamlServiceProvider26);
		((IDynamicResourceHandler)button5).SetDynamicResource(Button.TextProperty, dynamicResource23.Key);
		bindingExtension16.Path = "ContinueWithPasswordCommand";
		bindingExtension16.TypedBinding = new TypedBinding<SecretUserPageViewModel, IAsyncRelayCommand>((SecretUserPageViewModel P_0) => (P_0 != null) ? (P_0.ContinueWithPasswordCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<SecretUserPageViewModel, object>, string>[1]
		{
			new Tuple<Func<SecretUserPageViewModel, object>, string>((SecretUserPageViewModel P_0) => P_0, "ContinueWithPasswordCommand")
		});
		bindingExtension16.TypedBinding.Mode = bindingExtension16.Mode;
		bindingExtension16.TypedBinding.Converter = bindingExtension16.Converter;
		bindingExtension16.TypedBinding.ConverterParameter = bindingExtension16.ConverterParameter;
		bindingExtension16.TypedBinding.StringFormat = bindingExtension16.StringFormat;
		bindingExtension16.TypedBinding.Source = bindingExtension16.Source;
		bindingExtension16.TypedBinding.UpdateSourceEventName = bindingExtension16.UpdateSourceEventName;
		bindingExtension16.TypedBinding.FallbackValue = bindingExtension16.FallbackValue;
		bindingExtension16.TypedBinding.TargetNullValue = bindingExtension16.TargetNullValue;
		BindingBase typedBinding16 = bindingExtension16.TypedBinding;
		button5.SetBinding(Button.CommandProperty, typedBinding16);
		dynamicResourceExtension24.Key = "PrimaryOutlineButtonStyle";
		XamlServiceProvider xamlServiceProvider27 = new XamlServiceProvider();
		xamlServiceProvider27.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(212, 33)));
		DynamicResource dynamicResource24 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension24).ProvideValue((IServiceProvider)xamlServiceProvider27);
		((IDynamicResourceHandler)button5).SetDynamicResource(VisualElement.StyleProperty, dynamicResource24.Key);
		button5.SetValue(View.MarginProperty, new Thickness(0.0, 40.0, 0.0, 0.0));
		button5.SetValue(View.VerticalOptionsProperty, LayoutOptions.End);
		button5.SetValue(Element.AutomationIdProperty, "BtnEntryPassword-Login");
		grid3.Children.Add(button5);
		grid4.Children.Add(grid3);
		border.SetValue(Border.ContentProperty, grid4);
		grid5.Children.Add(border);
		label6.SetValue(Grid.RowProperty, 2);
		bindingExtension17.Path = "VersionApp";
		bindingExtension17.TypedBinding = new TypedBinding<SecretUserPageViewModel, string>((SecretUserPageViewModel P_0) => (P_0 != null) ? (P_0.VersionApp, true) : default((string, bool)), (SecretUserPageViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.VersionApp = P_1;
			}
		}, new Tuple<Func<SecretUserPageViewModel, object>, string>[1]
		{
			new Tuple<Func<SecretUserPageViewModel, object>, string>((SecretUserPageViewModel P_0) => P_0, "VersionApp")
		});
		bindingExtension17.TypedBinding.Mode = bindingExtension17.Mode;
		bindingExtension17.TypedBinding.Converter = bindingExtension17.Converter;
		bindingExtension17.TypedBinding.ConverterParameter = bindingExtension17.ConverterParameter;
		bindingExtension17.TypedBinding.StringFormat = bindingExtension17.StringFormat;
		bindingExtension17.TypedBinding.Source = bindingExtension17.Source;
		bindingExtension17.TypedBinding.UpdateSourceEventName = bindingExtension17.UpdateSourceEventName;
		bindingExtension17.TypedBinding.FallbackValue = bindingExtension17.FallbackValue;
		bindingExtension17.TypedBinding.TargetNullValue = bindingExtension17.TargetNullValue;
		BindingBase typedBinding17 = bindingExtension17.TypedBinding;
		label6.SetBinding(Label.TextProperty, typedBinding17);
		dynamicResourceExtension25.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider28 = new XamlServiceProvider();
		xamlServiceProvider28.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(223, 21)));
		DynamicResource dynamicResource25 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension25).ProvideValue((IServiceProvider)xamlServiceProvider28);
		((IDynamicResourceHandler)label6).SetDynamicResource(Label.TextColorProperty, dynamicResource25.Key);
		label6.SetValue(Label.FontSizeProperty, 14.0);
		label6.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Center);
		label6.SetValue(View.MarginProperty, new Thickness(0.0));
		label6.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.End);
		grid5.Children.Add(label6);
		customScrollView.Content = grid5;
		grid6.Children.Add(customScrollView);
		secretUserPageLoginPage.SetValue(ContentPage.ContentProperty, grid6);
	}
}
