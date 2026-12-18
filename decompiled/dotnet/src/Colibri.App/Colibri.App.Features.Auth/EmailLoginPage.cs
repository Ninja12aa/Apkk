using System;
using System.CodeDom.Compiler;
using System.Diagnostics.CodeAnalysis;
using System.Threading.Tasks;
using System.Windows.Input;
using Colibri.App.Controls;
using Colibri.App.ViewModels.Auth;
using CommunityToolkit.Maui.Converters;
using Microsoft.Maui;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Controls.Internals;
using Microsoft.Maui.Controls.Shapes;
using Microsoft.Maui.Controls.Xaml;
using Microsoft.Maui.Controls.Xaml.Internals;
using Microsoft.Maui.Converters;

namespace Colibri.App.Features.Auth;

[XamlFilePath("Features/Auth/EmailLoginPage.xaml")]
public class EmailLoginPage : BasePage
{
	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Entry EmailEntry;

	public EmailLoginPage(EmailLoginPageViewModel vm)
	{
		InitializeComponent();
		HideTabBar();
		HideNavBar();
		vm.Navigation = Navigation;
		BindingContext = vm;
	}

	protected override bool OnBackButtonPressed()
	{
		return true;
	}

	protected override async void OnAppearing()
	{
		base.OnAppearing();
		await Task.Delay(100);
		EmailEntry.Focus();
	}

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	[MemberNotNull("EmailEntry")]
	private void InitializeComponent()
	{
		DynamicResourceExtension dynamicResourceExtension = new DynamicResourceExtension();
		InvertedBoolConverter invertedBoolConverter = new InvertedBoolConverter();
		ResourceDictionary resourceDictionary = new ResourceDictionary();
		string value = "\uf053";
		BindingExtension bindingExtension = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension2 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension3 = new DynamicResourceExtension();
		Button button = new Button();
		BindingExtension bindingExtension2 = new BindingExtension();
		Image image = new Image();
		DynamicResourceExtension dynamicResourceExtension4 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension5 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension6 = new DynamicResourceExtension();
		Label label = new Label();
		DynamicResourceExtension dynamicResourceExtension7 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension8 = new DynamicResourceExtension();
		Label label2 = new Label();
		BindingExtension bindingExtension3 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension9 = new DynamicResourceExtension();
		Entry entry = new Entry();
		VerticalStackLayout verticalStackLayout = new VerticalStackLayout();
		DynamicResourceExtension dynamicResourceExtension10 = new DynamicResourceExtension();
		BindingExtension bindingExtension4 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension11 = new DynamicResourceExtension();
		Button button2 = new Button();
		Grid grid = new Grid();
		Border border = new Border();
		BindingExtension bindingExtension5 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension12 = new DynamicResourceExtension();
		Label label3 = new Label();
		Grid grid2 = new Grid();
		CustomScrollView customScrollView = new CustomScrollView();
		Grid grid3 = new Grid();
		EmailLoginPage emailLoginPage;
		NameScope nameScope = (NameScope)(NameScope.GetNameScope(emailLoginPage = this) ?? new NameScope());
		NameScope.SetNameScope(emailLoginPage, nameScope);
		grid3.transientNamescope = nameScope;
		button.transientNamescope = nameScope;
		customScrollView.transientNamescope = nameScope;
		grid2.transientNamescope = nameScope;
		image.transientNamescope = nameScope;
		border.transientNamescope = nameScope;
		grid.transientNamescope = nameScope;
		label.transientNamescope = nameScope;
		verticalStackLayout.transientNamescope = nameScope;
		label2.transientNamescope = nameScope;
		entry.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("EmailEntry", (object)entry);
		if (entry.StyleId == null)
		{
			entry.StyleId = "EmailEntry";
		}
		button2.transientNamescope = nameScope;
		label3.transientNamescope = nameScope;
		EmailEntry = entry;
		emailLoginPage.Resources = resourceDictionary;
		ICommunityToolkitValueConverter value2 = ((IMarkupExtension<ICommunityToolkitValueConverter>)invertedBoolConverter).ProvideValue((IServiceProvider)null);
		resourceDictionary.Add("InvertedBoolConverter", value2);
		dynamicResourceExtension.Key = "Background";
		XamlServiceProvider xamlServiceProvider = new XamlServiceProvider();
		xamlServiceProvider.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(11, 5)));
		DynamicResource dynamicResource = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension).ProvideValue((IServiceProvider)xamlServiceProvider);
		((IDynamicResourceHandler)emailLoginPage).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource.Key);
		emailLoginPage.Resources = resourceDictionary;
		grid3.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star)));
		grid3.SetValue(Microsoft.Maui.Controls.Layout.PaddingProperty, new Thickness(0.0));
		button.SetValue(Grid.RowProperty, 0);
		button.SetValue(Button.TextProperty, value);
		bindingExtension.Path = "OnBackCustomButtonCommand";
		bindingExtension.TypedBinding = new TypedBinding<EmailLoginPageViewModel, ICommand>((EmailLoginPageViewModel P_0) => (P_0 != null) ? (P_0.OnBackCustomButtonCommand, true) : default((ICommand, bool)), null, new Tuple<Func<EmailLoginPageViewModel, object>, string>[1]
		{
			new Tuple<Func<EmailLoginPageViewModel, object>, string>((EmailLoginPageViewModel P_0) => P_0, "OnBackCustomButtonCommand")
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
		xamlServiceProvider2.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(25, 13)));
		DynamicResource dynamicResource2 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension2).ProvideValue((IServiceProvider)xamlServiceProvider2);
		((IDynamicResourceHandler)button).SetDynamicResource(Button.TextColorProperty, dynamicResource2.Key);
		button.SetValue(Button.FontFamilyProperty, "FASolid");
		button.SetValue(Button.FontAutoScalingEnabledProperty, false);
		button.SetValue(Button.FontSizeProperty, 24.0);
		button.SetValue(VisualElement.HeightRequestProperty, 45.0);
		dynamicResourceExtension3.Key = "Background";
		XamlServiceProvider xamlServiceProvider3 = new XamlServiceProvider();
		xamlServiceProvider3.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(30, 13)));
		DynamicResource dynamicResource3 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension3).ProvideValue((IServiceProvider)xamlServiceProvider3);
		((IDynamicResourceHandler)button).SetDynamicResource(VisualElement.BackgroundProperty, dynamicResource3.Key);
		button.SetValue(View.MarginProperty, new Thickness(14.0, 0.0));
		button.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		button.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Start);
		grid3.Children.Add(button);
		customScrollView.SetValue(Grid.RowProperty, 1);
		customScrollView.SetValue(ScrollView.PaddingProperty, new Thickness(0.0, 0.0, 0.0, 18.0));
		grid2.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star), new RowDefinition(GridLength.Auto)));
		grid2.SetValue(View.MarginProperty, new Thickness(18.0));
		image.SetValue(Grid.RowProperty, 0);
		bindingExtension2.Path = "ImageLogo";
		bindingExtension2.TypedBinding = new TypedBinding<EmailLoginPageViewModel, string>((EmailLoginPageViewModel P_0) => (P_0 != null) ? (P_0.ImageLogo, true) : default((string, bool)), (EmailLoginPageViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.ImageLogo = P_1;
			}
		}, new Tuple<Func<EmailLoginPageViewModel, object>, string>[1]
		{
			new Tuple<Func<EmailLoginPageViewModel, object>, string>((EmailLoginPageViewModel P_0) => P_0, "ImageLogo")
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
		image.SetBinding(Image.SourceProperty, typedBinding2);
		image.SetValue(VisualElement.HeightRequestProperty, 70.0);
		image.SetValue(View.MarginProperty, new Thickness(0.0));
		image.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		image.SetValue(View.VerticalOptionsProperty, LayoutOptions.Start);
		image.SetValue(SemanticProperties.DescriptionProperty, "Login");
		grid2.Children.Add(image);
		border.SetValue(Grid.RowProperty, 1);
		dynamicResourceExtension4.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider4 = new XamlServiceProvider();
		xamlServiceProvider4.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(52, 21)));
		DynamicResource dynamicResource4 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension4).ProvideValue((IServiceProvider)xamlServiceProvider4);
		((IDynamicResourceHandler)border).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource4.Key);
		border.SetValue(Border.StrokeShapeProperty, new RoundRectangle
		{
			CornerRadius = new CornerRadius(8.0, 8.0, 8.0, 8.0)
		});
		border.SetValue(View.MarginProperty, new Thickness(0.0, 40.0, 0.0, 20.0));
		border.SetValue(Border.PaddingProperty, new Thickness(18.0));
		grid.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star), new RowDefinition(GridLength.Auto)));
		label.SetValue(Grid.RowProperty, 0);
		dynamicResourceExtension5.Key = "LBTSS";
		XamlServiceProvider xamlServiceProvider5 = new XamlServiceProvider();
		xamlServiceProvider5.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(60, 29)));
		DynamicResource dynamicResource5 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension5).ProvideValue((IServiceProvider)xamlServiceProvider5);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextProperty, dynamicResource5.Key);
		dynamicResourceExtension6.Key = "Default80";
		XamlServiceProvider xamlServiceProvider6 = new XamlServiceProvider();
		xamlServiceProvider6.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(61, 29)));
		DynamicResource dynamicResource6 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension6).ProvideValue((IServiceProvider)xamlServiceProvider6);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextColorProperty, dynamicResource6.Key);
		label.SetValue(Label.FontSizeProperty, 22.0);
		label.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label.SetValue(View.MarginProperty, new Thickness(0.0, 20.0));
		label.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
		label.SetValue(Element.AutomationIdProperty, "LblSignInEmail-Login");
		grid.Children.Add(label);
		verticalStackLayout.SetValue(Grid.RowProperty, 1);
		verticalStackLayout.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		dynamicResourceExtension7.Key = "LBL_LG_EMAIL";
		XamlServiceProvider xamlServiceProvider7 = new XamlServiceProvider();
		xamlServiceProvider7.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(70, 33)));
		DynamicResource dynamicResource7 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension7).ProvideValue((IServiceProvider)xamlServiceProvider7);
		((IDynamicResourceHandler)label2).SetDynamicResource(Label.TextProperty, dynamicResource7.Key);
		dynamicResourceExtension8.Key = "Default60";
		XamlServiceProvider xamlServiceProvider8 = new XamlServiceProvider();
		xamlServiceProvider8.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(71, 33)));
		DynamicResource dynamicResource8 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension8).ProvideValue((IServiceProvider)xamlServiceProvider8);
		((IDynamicResourceHandler)label2).SetDynamicResource(Label.TextColorProperty, dynamicResource8.Key);
		label2.SetValue(Label.FontSizeProperty, 16.0);
		label2.SetValue(Label.FontFamilyProperty, "Roboto-Regular");
		label2.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
		label2.SetValue(Element.AutomationIdProperty, "LblHeaderEmail-Login");
		verticalStackLayout.Children.Add(label2);
		bindingExtension3.Path = "Email";
		bindingExtension3.TypedBinding = new TypedBinding<EmailLoginPageViewModel, string>((EmailLoginPageViewModel P_0) => (P_0 != null) ? (P_0.Email, true) : default((string, bool)), (EmailLoginPageViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.Email = P_1;
			}
		}, new Tuple<Func<EmailLoginPageViewModel, object>, string>[1]
		{
			new Tuple<Func<EmailLoginPageViewModel, object>, string>((EmailLoginPageViewModel P_0) => P_0, "Email")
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
		entry.SetBinding(Entry.TextProperty, typedBinding3);
		entry.SetValue(InputView.TextTransformProperty, TextTransform.Default);
		entry.SetValue(Entry.KeyboardProperty, new KeyboardTypeConverter().ConvertFromInvariantString("Email"));
		entry.SetValue(Entry.IsTextPredictionEnabledProperty, false);
		dynamicResourceExtension9.Key = "PHTE";
		XamlServiceProvider xamlServiceProvider9 = new XamlServiceProvider();
		xamlServiceProvider9.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(82, 33)));
		DynamicResource dynamicResource9 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension9).ProvideValue((IServiceProvider)xamlServiceProvider9);
		((IDynamicResourceHandler)entry).SetDynamicResource(Entry.PlaceholderProperty, dynamicResource9.Key);
		entry.SetValue(Element.AutomationIdProperty, "EntryEmail-Login");
		verticalStackLayout.Children.Add(entry);
		grid.Children.Add(verticalStackLayout);
		button2.SetValue(Grid.RowProperty, 2);
		dynamicResourceExtension10.Key = "BNTC";
		XamlServiceProvider xamlServiceProvider10 = new XamlServiceProvider();
		xamlServiceProvider10.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(88, 29)));
		DynamicResource dynamicResource10 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension10).ProvideValue((IServiceProvider)xamlServiceProvider10);
		((IDynamicResourceHandler)button2).SetDynamicResource(Button.TextProperty, dynamicResource10.Key);
		bindingExtension4.Path = "ContinueCommand";
		bindingExtension4.TypedBinding = new TypedBinding<EmailLoginPageViewModel, ICommand>((EmailLoginPageViewModel P_0) => (P_0 != null) ? (P_0.ContinueCommand, true) : default((ICommand, bool)), null, new Tuple<Func<EmailLoginPageViewModel, object>, string>[1]
		{
			new Tuple<Func<EmailLoginPageViewModel, object>, string>((EmailLoginPageViewModel P_0) => P_0, "ContinueCommand")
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
		button2.SetBinding(Button.CommandProperty, typedBinding4);
		dynamicResourceExtension11.Key = "PrimaryButtonStyle";
		XamlServiceProvider xamlServiceProvider11 = new XamlServiceProvider();
		xamlServiceProvider11.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(90, 29)));
		DynamicResource dynamicResource11 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension11).ProvideValue((IServiceProvider)xamlServiceProvider11);
		((IDynamicResourceHandler)button2).SetDynamicResource(VisualElement.StyleProperty, dynamicResource11.Key);
		button2.SetValue(View.MarginProperty, new Thickness(0.0, 20.0, 0.0, 10.0));
		button2.SetValue(Element.AutomationIdProperty, "BtnEmail-Login");
		grid.Children.Add(button2);
		border.SetValue(Border.ContentProperty, grid);
		grid2.Children.Add(border);
		label3.SetValue(Grid.RowProperty, 2);
		bindingExtension5.Path = "VersionApp";
		bindingExtension5.TypedBinding = new TypedBinding<EmailLoginPageViewModel, string>((EmailLoginPageViewModel P_0) => (P_0 != null) ? (P_0.VersionApp, true) : default((string, bool)), (EmailLoginPageViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.VersionApp = P_1;
			}
		}, new Tuple<Func<EmailLoginPageViewModel, object>, string>[1]
		{
			new Tuple<Func<EmailLoginPageViewModel, object>, string>((EmailLoginPageViewModel P_0) => P_0, "VersionApp")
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
		label3.SetBinding(Label.TextProperty, typedBinding5);
		dynamicResourceExtension12.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider12 = new XamlServiceProvider();
		xamlServiceProvider12.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(99, 21)));
		DynamicResource dynamicResource12 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension12).ProvideValue((IServiceProvider)xamlServiceProvider12);
		((IDynamicResourceHandler)label3).SetDynamicResource(Label.TextColorProperty, dynamicResource12.Key);
		label3.SetValue(Label.FontSizeProperty, 14.0);
		label3.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Center);
		label3.SetValue(View.MarginProperty, new Thickness(0.0));
		label3.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.End);
		grid2.Children.Add(label3);
		customScrollView.Content = grid2;
		grid3.Children.Add(customScrollView);
		emailLoginPage.SetValue(ContentPage.ContentProperty, grid3);
	}
}
