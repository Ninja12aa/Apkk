using System;
using System.CodeDom.Compiler;
using Colibri.App.Controls;
using Colibri.App.ViewModels.Home.Menu;
using CommunityToolkit.Mvvm.Input;
using Microsoft.Maui;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Controls.Internals;
using Microsoft.Maui.Controls.Shapes;
using Microsoft.Maui.Controls.Xaml;
using Microsoft.Maui.Controls.Xaml.Internals;
using Microsoft.Maui.Graphics;

namespace Colibri.App.Features.Home.Menu;

[XamlFilePath("Features/Home/Menu/MyProfilePage.xaml")]
public class MyProfilePage : BasePage
{
	public MyProfilePage(MyProfilePageViewModel vm)
	{
		InitializeComponent();
		HideTabBar();
		BindingContext = vm;
	}

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private void InitializeComponent()
	{
		DynamicResourceExtension dynamicResourceExtension = new DynamicResourceExtension();
		CustomNavBar customNavBar = new CustomNavBar();
		DynamicResourceExtension dynamicResourceExtension2 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension3 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension4 = new DynamicResourceExtension();
		Label label = new Label();
		DynamicResourceExtension dynamicResourceExtension5 = new DynamicResourceExtension();
		BoxView boxView = new BoxView();
		DynamicResourceExtension dynamicResourceExtension6 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension7 = new DynamicResourceExtension();
		Label label2 = new Label();
		BindingExtension bindingExtension = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension8 = new DynamicResourceExtension();
		Label label3 = new Label();
		VerticalStackLayout verticalStackLayout = new VerticalStackLayout();
		DynamicResourceExtension dynamicResourceExtension9 = new DynamicResourceExtension();
		BoxView boxView2 = new BoxView();
		BindingExtension bindingExtension2 = new BindingExtension();
		TapGestureRecognizer tapGestureRecognizer = new TapGestureRecognizer();
		DynamicResourceExtension dynamicResourceExtension10 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension11 = new DynamicResourceExtension();
		Label label4 = new Label();
		BindingExtension bindingExtension3 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension12 = new DynamicResourceExtension();
		Label label5 = new Label();
		BindingExtension bindingExtension4 = new BindingExtension();
		BindingExtension bindingExtension5 = new BindingExtension();
		string value = "\uf044";
		DynamicResourceExtension dynamicResourceExtension13 = new DynamicResourceExtension();
		Button button = new Button();
		Grid grid = new Grid();
		VerticalStackLayout verticalStackLayout2 = new VerticalStackLayout();
		DynamicResourceExtension dynamicResourceExtension14 = new DynamicResourceExtension();
		BoxView boxView3 = new BoxView();
		BindingExtension bindingExtension6 = new BindingExtension();
		TapGestureRecognizer tapGestureRecognizer2 = new TapGestureRecognizer();
		DynamicResourceExtension dynamicResourceExtension15 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension16 = new DynamicResourceExtension();
		Label label6 = new Label();
		BindingExtension bindingExtension7 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension17 = new DynamicResourceExtension();
		Label label7 = new Label();
		BindingExtension bindingExtension8 = new BindingExtension();
		string value2 = "\uf044";
		BindingExtension bindingExtension9 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension18 = new DynamicResourceExtension();
		Button button2 = new Button();
		Grid grid2 = new Grid();
		VerticalStackLayout verticalStackLayout3 = new VerticalStackLayout();
		DynamicResourceExtension dynamicResourceExtension19 = new DynamicResourceExtension();
		BoxView boxView4 = new BoxView();
		DynamicResourceExtension dynamicResourceExtension20 = new DynamicResourceExtension();
		BindingExtension bindingExtension10 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension21 = new DynamicResourceExtension();
		Button button3 = new Button();
		Grid grid3 = new Grid();
		Border border = new Border();
		Grid grid4 = new Grid();
		ScrollView scrollView = new ScrollView();
		Grid grid5 = new Grid();
		MyProfilePage myProfilePage;
		NameScope value3 = (NameScope)(NameScope.GetNameScope(myProfilePage = this) ?? new NameScope());
		NameScope.SetNameScope(myProfilePage, value3);
		grid5.transientNamescope = value3;
		customNavBar.transientNamescope = value3;
		scrollView.transientNamescope = value3;
		grid4.transientNamescope = value3;
		border.transientNamescope = value3;
		grid3.transientNamescope = value3;
		label.transientNamescope = value3;
		boxView.transientNamescope = value3;
		verticalStackLayout.transientNamescope = value3;
		label2.transientNamescope = value3;
		label3.transientNamescope = value3;
		boxView2.transientNamescope = value3;
		verticalStackLayout2.transientNamescope = value3;
		grid.transientNamescope = value3;
		tapGestureRecognizer.transientNamescope = value3;
		label4.transientNamescope = value3;
		label5.transientNamescope = value3;
		button.transientNamescope = value3;
		boxView3.transientNamescope = value3;
		verticalStackLayout3.transientNamescope = value3;
		grid2.transientNamescope = value3;
		tapGestureRecognizer2.transientNamescope = value3;
		label6.transientNamescope = value3;
		label7.transientNamescope = value3;
		button2.transientNamescope = value3;
		boxView4.transientNamescope = value3;
		button3.transientNamescope = value3;
		dynamicResourceExtension.Key = "Background";
		XamlServiceProvider xamlServiceProvider = new XamlServiceProvider();
		xamlServiceProvider.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(10, 5)));
		DynamicResource dynamicResource = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension).ProvideValue((IServiceProvider)xamlServiceProvider);
		((IDynamicResourceHandler)myProfilePage).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource.Key);
		grid5.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star)));
		customNavBar.SetValue(Grid.RowProperty, 0);
		grid5.Children.Add(customNavBar);
		scrollView.SetValue(Grid.RowProperty, 1);
		scrollView.SetValue(ScrollView.PaddingProperty, new Thickness(0.0, 0.0, 0.0, 0.0));
		grid4.SetValue(Grid.RowProperty, 1);
		grid4.SetValue(Grid.RowSpacingProperty, 25.0);
		grid4.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Star), new RowDefinition(GridLength.Auto)));
		dynamicResourceExtension2.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider2 = new XamlServiceProvider();
		xamlServiceProvider2.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(22, 21)));
		DynamicResource dynamicResource2 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension2).ProvideValue((IServiceProvider)xamlServiceProvider2);
		((IDynamicResourceHandler)border).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource2.Key);
		border.SetValue(View.MarginProperty, new Thickness(18.0));
		border.SetValue(Border.PaddingProperty, new Thickness(20.0));
		border.SetValue(Border.StrokeShapeProperty, new RoundRectangle
		{
			CornerRadius = new CornerRadius(8.0, 8.0, 8.0, 8.0)
		});
		grid3.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star)));
		label.SetValue(Grid.RowProperty, 0);
		dynamicResourceExtension3.Key = "LBTPD";
		XamlServiceProvider xamlServiceProvider3 = new XamlServiceProvider();
		xamlServiceProvider3.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(30, 29)));
		DynamicResource dynamicResource3 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension3).ProvideValue((IServiceProvider)xamlServiceProvider3);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextProperty, dynamicResource3.Key);
		label.SetValue(Label.PaddingProperty, new Thickness(0.0, 20.0, 20.0, 0.0));
		label.SetValue(View.MarginProperty, new Thickness(0.0, 0.0, 0.0, 20.0));
		dynamicResourceExtension4.Key = "Default80";
		XamlServiceProvider xamlServiceProvider4 = new XamlServiceProvider();
		xamlServiceProvider4.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(33, 29)));
		DynamicResource dynamicResource4 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension4).ProvideValue((IServiceProvider)xamlServiceProvider4);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextColorProperty, dynamicResource4.Key);
		label.SetValue(Label.FontSizeProperty, 20.0);
		label.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label.SetValue(Element.AutomationIdProperty, "LblPersonalInfoCard-MyProfile");
		grid3.Children.Add(label);
		boxView.SetValue(Grid.RowProperty, 1);
		dynamicResourceExtension5.Key = "LineStyle";
		XamlServiceProvider xamlServiceProvider5 = new XamlServiceProvider();
		xamlServiceProvider5.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(40, 29)));
		DynamicResource dynamicResource5 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension5).ProvideValue((IServiceProvider)xamlServiceProvider5);
		((IDynamicResourceHandler)boxView).SetDynamicResource(VisualElement.StyleProperty, dynamicResource5.Key);
		boxView.SetValue(View.MarginProperty, new Thickness(0.0));
		grid3.Children.Add(boxView);
		verticalStackLayout.SetValue(Grid.RowProperty, 2);
		verticalStackLayout.SetValue(Grid.ColumnProperty, 0);
		verticalStackLayout.SetValue(View.VerticalOptionsProperty, LayoutOptions.Start);
		verticalStackLayout.SetValue(Microsoft.Maui.Controls.Layout.PaddingProperty, new Thickness(0.0, 10.0, 0.0, 10.0));
		dynamicResourceExtension6.Key = "LBTN";
		XamlServiceProvider xamlServiceProvider6 = new XamlServiceProvider();
		xamlServiceProvider6.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(50, 33)));
		DynamicResource dynamicResource6 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension6).ProvideValue((IServiceProvider)xamlServiceProvider6);
		((IDynamicResourceHandler)label2).SetDynamicResource(Label.TextProperty, dynamicResource6.Key);
		dynamicResourceExtension7.Key = "Default40";
		XamlServiceProvider xamlServiceProvider7 = new XamlServiceProvider();
		xamlServiceProvider7.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(51, 33)));
		DynamicResource dynamicResource7 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension7).ProvideValue((IServiceProvider)xamlServiceProvider7);
		((IDynamicResourceHandler)label2).SetDynamicResource(Label.TextColorProperty, dynamicResource7.Key);
		label2.SetValue(Label.FontAttributesProperty, FontAttributes.None);
		label2.SetValue(Label.FontSizeProperty, 12.0);
		label2.SetValue(Element.AutomationIdProperty, "LblName-MyProfile");
		verticalStackLayout.Children.Add(label2);
		bindingExtension.Path = "UserName";
		bindingExtension.TypedBinding = new TypedBinding<MyProfilePageViewModel, string>((MyProfilePageViewModel P_0) => (P_0 != null) ? (P_0.UserName, true) : default((string, bool)), (MyProfilePageViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.UserName = P_1;
			}
		}, new Tuple<Func<MyProfilePageViewModel, object>, string>[1]
		{
			new Tuple<Func<MyProfilePageViewModel, object>, string>((MyProfilePageViewModel P_0) => P_0, "UserName")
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
		label3.SetBinding(Label.TextProperty, typedBinding);
		label3.SetValue(View.MarginProperty, new Thickness(0.0, 8.0, 0.0, 0.0));
		dynamicResourceExtension8.Key = "Default80";
		XamlServiceProvider xamlServiceProvider8 = new XamlServiceProvider();
		xamlServiceProvider8.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(59, 33)));
		DynamicResource dynamicResource8 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension8).ProvideValue((IServiceProvider)xamlServiceProvider8);
		((IDynamicResourceHandler)label3).SetDynamicResource(Label.TextColorProperty, dynamicResource8.Key);
		label3.SetValue(Label.FontSizeProperty, 16.0);
		label3.SetValue(Element.AutomationIdProperty, "LblNameValue-MyProfile");
		verticalStackLayout.Children.Add(label3);
		grid3.Children.Add(verticalStackLayout);
		boxView2.SetValue(Grid.RowProperty, 3);
		dynamicResourceExtension9.Key = "LineStyle";
		XamlServiceProvider xamlServiceProvider9 = new XamlServiceProvider();
		xamlServiceProvider9.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(66, 29)));
		DynamicResource dynamicResource9 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension9).ProvideValue((IServiceProvider)xamlServiceProvider9);
		((IDynamicResourceHandler)boxView2).SetDynamicResource(VisualElement.StyleProperty, dynamicResource9.Key);
		boxView2.SetValue(View.MarginProperty, new Thickness(0.0));
		grid3.Children.Add(boxView2);
		verticalStackLayout2.SetValue(Grid.RowProperty, 4);
		verticalStackLayout2.SetValue(Grid.ColumnProperty, 0);
		verticalStackLayout2.SetValue(View.VerticalOptionsProperty, LayoutOptions.Start);
		verticalStackLayout2.SetValue(Microsoft.Maui.Controls.Layout.PaddingProperty, new Thickness(0.0, 10.0, 0.0, 10.0));
		grid.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto)));
		grid.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Star), new ColumnDefinition(GridLength.Auto)));
		bindingExtension2.Path = "UpdateEmailCommand";
		bindingExtension2.TypedBinding = new TypedBinding<MyProfilePageViewModel, IAsyncRelayCommand>((MyProfilePageViewModel P_0) => (P_0 != null) ? (P_0.UpdateEmailCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<MyProfilePageViewModel, object>, string>[1]
		{
			new Tuple<Func<MyProfilePageViewModel, object>, string>((MyProfilePageViewModel P_0) => P_0, "UpdateEmailCommand")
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
		grid.GestureRecognizers.Add(tapGestureRecognizer);
		dynamicResourceExtension10.Key = "LBTE";
		XamlServiceProvider xamlServiceProvider10 = new XamlServiceProvider();
		xamlServiceProvider10.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(79, 37)));
		DynamicResource dynamicResource10 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension10).ProvideValue((IServiceProvider)xamlServiceProvider10);
		((IDynamicResourceHandler)label4).SetDynamicResource(Label.TextProperty, dynamicResource10.Key);
		dynamicResourceExtension11.Key = "Default40";
		XamlServiceProvider xamlServiceProvider11 = new XamlServiceProvider();
		xamlServiceProvider11.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(80, 37)));
		DynamicResource dynamicResource11 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension11).ProvideValue((IServiceProvider)xamlServiceProvider11);
		((IDynamicResourceHandler)label4).SetDynamicResource(Label.TextColorProperty, dynamicResource11.Key);
		label4.SetValue(Label.FontAttributesProperty, FontAttributes.None);
		label4.SetValue(Label.FontSizeProperty, 12.0);
		label4.SetValue(Element.AutomationIdProperty, "LblEmail-MyProfile");
		grid.Children.Add(label4);
		label5.SetValue(Grid.RowProperty, 1);
		bindingExtension3.Path = "EmailMasked";
		bindingExtension3.TypedBinding = new TypedBinding<MyProfilePageViewModel, string>((MyProfilePageViewModel P_0) => (P_0 != null) ? (P_0.EmailMasked, true) : default((string, bool)), (MyProfilePageViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.EmailMasked = P_1;
			}
		}, new Tuple<Func<MyProfilePageViewModel, object>, string>[1]
		{
			new Tuple<Func<MyProfilePageViewModel, object>, string>((MyProfilePageViewModel P_0) => P_0, "EmailMasked")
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
		label5.SetBinding(Label.TextProperty, typedBinding3);
		label5.SetValue(View.MarginProperty, new Thickness(0.0, 8.0, 0.0, 0.0));
		dynamicResourceExtension12.Key = "Default80";
		XamlServiceProvider xamlServiceProvider12 = new XamlServiceProvider();
		xamlServiceProvider12.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(89, 37)));
		DynamicResource dynamicResource12 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension12).ProvideValue((IServiceProvider)xamlServiceProvider12);
		((IDynamicResourceHandler)label5).SetDynamicResource(Label.TextColorProperty, dynamicResource12.Key);
		label5.SetValue(Label.FontSizeProperty, 16.0);
		label5.SetValue(Element.AutomationIdProperty, "LblEmailValue-MyProfile");
		grid.Children.Add(label5);
		button.SetValue(Grid.RowProperty, 1);
		button.SetValue(Grid.RowSpanProperty, 2);
		button.SetValue(Grid.ColumnProperty, 1);
		button.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		bindingExtension4.Path = "ActiveUpdateEmailIcon";
		bindingExtension4.TypedBinding = new TypedBinding<MyProfilePageViewModel, bool>((MyProfilePageViewModel P_0) => (P_0 != null) ? (P_0.ActiveUpdateEmailIcon, true) : default((bool, bool)), (MyProfilePageViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.ActiveUpdateEmailIcon = P_1;
			}
		}, new Tuple<Func<MyProfilePageViewModel, object>, string>[1]
		{
			new Tuple<Func<MyProfilePageViewModel, object>, string>((MyProfilePageViewModel P_0) => P_0, "ActiveUpdateEmailIcon")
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
		button.SetBinding(VisualElement.IsVisibleProperty, typedBinding4);
		button.SetValue(VisualElement.BackgroundColorProperty, Colors.Transparent);
		bindingExtension5.Path = "UpdateEmailCommand";
		bindingExtension5.TypedBinding = new TypedBinding<MyProfilePageViewModel, IAsyncRelayCommand>((MyProfilePageViewModel P_0) => (P_0 != null) ? (P_0.UpdateEmailCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<MyProfilePageViewModel, object>, string>[1]
		{
			new Tuple<Func<MyProfilePageViewModel, object>, string>((MyProfilePageViewModel P_0) => P_0, "UpdateEmailCommand")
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
		button.SetValue(Button.TextProperty, value);
		button.SetValue(Button.FontSizeProperty, 16.0);
		dynamicResourceExtension13.Key = "Default50";
		XamlServiceProvider xamlServiceProvider13 = new XamlServiceProvider();
		xamlServiceProvider13.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(102, 37)));
		DynamicResource dynamicResource13 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension13).ProvideValue((IServiceProvider)xamlServiceProvider13);
		((IDynamicResourceHandler)button).SetDynamicResource(Button.TextColorProperty, dynamicResource13.Key);
		button.SetValue(Button.FontFamilyProperty, "FASolid");
		grid.Children.Add(button);
		verticalStackLayout2.Children.Add(grid);
		grid3.Children.Add(verticalStackLayout2);
		boxView3.SetValue(Grid.RowProperty, 5);
		dynamicResourceExtension14.Key = "LineStyle";
		XamlServiceProvider xamlServiceProvider14 = new XamlServiceProvider();
		xamlServiceProvider14.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(113, 29)));
		DynamicResource dynamicResource14 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension14).ProvideValue((IServiceProvider)xamlServiceProvider14);
		((IDynamicResourceHandler)boxView3).SetDynamicResource(VisualElement.StyleProperty, dynamicResource14.Key);
		boxView3.SetValue(View.MarginProperty, new Thickness(0.0));
		grid3.Children.Add(boxView3);
		verticalStackLayout3.SetValue(Grid.RowProperty, 6);
		verticalStackLayout3.SetValue(View.VerticalOptionsProperty, LayoutOptions.Start);
		verticalStackLayout3.SetValue(Microsoft.Maui.Controls.Layout.PaddingProperty, new Thickness(0.0, 10.0, 0.0, 10.0));
		grid2.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto)));
		grid2.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Star), new ColumnDefinition(GridLength.Auto)));
		bindingExtension6.Path = "UpdatePhoneCommand";
		bindingExtension6.TypedBinding = new TypedBinding<MyProfilePageViewModel, IAsyncRelayCommand>((MyProfilePageViewModel P_0) => (P_0 != null) ? (P_0.UpdatePhoneCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<MyProfilePageViewModel, object>, string>[1]
		{
			new Tuple<Func<MyProfilePageViewModel, object>, string>((MyProfilePageViewModel P_0) => P_0, "UpdatePhoneCommand")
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
		tapGestureRecognizer2.SetBinding(TapGestureRecognizer.CommandProperty, typedBinding6);
		grid2.GestureRecognizers.Add(tapGestureRecognizer2);
		dynamicResourceExtension15.Key = "LBTCP";
		XamlServiceProvider xamlServiceProvider15 = new XamlServiceProvider();
		xamlServiceProvider15.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(124, 37)));
		DynamicResource dynamicResource15 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension15).ProvideValue((IServiceProvider)xamlServiceProvider15);
		((IDynamicResourceHandler)label6).SetDynamicResource(Label.TextProperty, dynamicResource15.Key);
		dynamicResourceExtension16.Key = "Default40";
		XamlServiceProvider xamlServiceProvider16 = new XamlServiceProvider();
		xamlServiceProvider16.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(125, 37)));
		DynamicResource dynamicResource16 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension16).ProvideValue((IServiceProvider)xamlServiceProvider16);
		((IDynamicResourceHandler)label6).SetDynamicResource(Label.TextColorProperty, dynamicResource16.Key);
		label6.SetValue(Label.FontAttributesProperty, FontAttributes.None);
		label6.SetValue(Label.FontSizeProperty, 12.0);
		label6.SetValue(Element.AutomationIdProperty, "LblPhone-MyProfile");
		grid2.Children.Add(label6);
		label7.SetValue(Grid.RowProperty, 1);
		bindingExtension7.Path = "PhoneMasked";
		bindingExtension7.TypedBinding = new TypedBinding<MyProfilePageViewModel, string>((MyProfilePageViewModel P_0) => (P_0 != null) ? (P_0.PhoneMasked, true) : default((string, bool)), (MyProfilePageViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.PhoneMasked = P_1;
			}
		}, new Tuple<Func<MyProfilePageViewModel, object>, string>[1]
		{
			new Tuple<Func<MyProfilePageViewModel, object>, string>((MyProfilePageViewModel P_0) => P_0, "PhoneMasked")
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
		label7.SetBinding(Label.TextProperty, typedBinding7);
		label7.SetValue(View.MarginProperty, new Thickness(0.0, 8.0, 0.0, 0.0));
		dynamicResourceExtension17.Key = "Default80";
		XamlServiceProvider xamlServiceProvider17 = new XamlServiceProvider();
		xamlServiceProvider17.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(134, 37)));
		DynamicResource dynamicResource17 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension17).ProvideValue((IServiceProvider)xamlServiceProvider17);
		((IDynamicResourceHandler)label7).SetDynamicResource(Label.TextColorProperty, dynamicResource17.Key);
		label7.SetValue(Label.FontSizeProperty, 16.0);
		label7.SetValue(Element.AutomationIdProperty, "LblPhoneValue-MyProfile");
		grid2.Children.Add(label7);
		button2.SetValue(Grid.RowProperty, 1);
		button2.SetValue(Grid.RowSpanProperty, 2);
		button2.SetValue(Grid.ColumnProperty, 1);
		button2.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		bindingExtension8.Path = "ActiveUpdatePhoneIcon";
		bindingExtension8.TypedBinding = new TypedBinding<MyProfilePageViewModel, bool>((MyProfilePageViewModel P_0) => (P_0 != null) ? (P_0.ActiveUpdatePhoneIcon, true) : default((bool, bool)), (MyProfilePageViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.ActiveUpdatePhoneIcon = P_1;
			}
		}, new Tuple<Func<MyProfilePageViewModel, object>, string>[1]
		{
			new Tuple<Func<MyProfilePageViewModel, object>, string>((MyProfilePageViewModel P_0) => P_0, "ActiveUpdatePhoneIcon")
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
		button2.SetBinding(VisualElement.IsVisibleProperty, typedBinding8);
		button2.SetValue(VisualElement.BackgroundColorProperty, Colors.Transparent);
		button2.SetValue(Button.TextProperty, value2);
		button2.SetValue(Button.FontSizeProperty, 16.0);
		bindingExtension9.Path = "UpdatePhoneCommand";
		bindingExtension9.TypedBinding = new TypedBinding<MyProfilePageViewModel, IAsyncRelayCommand>((MyProfilePageViewModel P_0) => (P_0 != null) ? (P_0.UpdatePhoneCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<MyProfilePageViewModel, object>, string>[1]
		{
			new Tuple<Func<MyProfilePageViewModel, object>, string>((MyProfilePageViewModel P_0) => P_0, "UpdatePhoneCommand")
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
		button2.SetBinding(Button.CommandProperty, typedBinding9);
		dynamicResourceExtension18.Key = "Default50";
		XamlServiceProvider xamlServiceProvider18 = new XamlServiceProvider();
		xamlServiceProvider18.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(147, 37)));
		DynamicResource dynamicResource18 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension18).ProvideValue((IServiceProvider)xamlServiceProvider18);
		((IDynamicResourceHandler)button2).SetDynamicResource(Button.TextColorProperty, dynamicResource18.Key);
		button2.SetValue(Button.FontFamilyProperty, "FASolid");
		grid2.Children.Add(button2);
		verticalStackLayout3.Children.Add(grid2);
		grid3.Children.Add(verticalStackLayout3);
		boxView4.SetValue(Grid.RowProperty, 7);
		dynamicResourceExtension19.Key = "LineStyle";
		XamlServiceProvider xamlServiceProvider19 = new XamlServiceProvider();
		xamlServiceProvider19.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(157, 29)));
		DynamicResource dynamicResource19 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension19).ProvideValue((IServiceProvider)xamlServiceProvider19);
		((IDynamicResourceHandler)boxView4).SetDynamicResource(VisualElement.StyleProperty, dynamicResource19.Key);
		boxView4.SetValue(View.MarginProperty, new Thickness(0.0));
		grid3.Children.Add(boxView4);
		button3.SetValue(Grid.RowProperty, 8);
		dynamicResourceExtension20.Key = "PrimaryButtonStyle";
		XamlServiceProvider xamlServiceProvider20 = new XamlServiceProvider();
		xamlServiceProvider20.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(162, 29)));
		DynamicResource dynamicResource20 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension20).ProvideValue((IServiceProvider)xamlServiceProvider20);
		((IDynamicResourceHandler)button3).SetDynamicResource(VisualElement.StyleProperty, dynamicResource20.Key);
		bindingExtension10.Path = "CloseSessionCommand";
		bindingExtension10.TypedBinding = new TypedBinding<MyProfilePageViewModel, IAsyncRelayCommand>((MyProfilePageViewModel P_0) => (P_0 != null) ? (P_0.CloseSessionCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<MyProfilePageViewModel, object>, string>[1]
		{
			new Tuple<Func<MyProfilePageViewModel, object>, string>((MyProfilePageViewModel P_0) => P_0, "CloseSessionCommand")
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
		button3.SetBinding(Button.CommandProperty, typedBinding10);
		dynamicResourceExtension21.Key = "BNTCS";
		XamlServiceProvider xamlServiceProvider21 = new XamlServiceProvider();
		xamlServiceProvider21.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(164, 29)));
		DynamicResource dynamicResource21 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension21).ProvideValue((IServiceProvider)xamlServiceProvider21);
		((IDynamicResourceHandler)button3).SetDynamicResource(Button.TextProperty, dynamicResource21.Key);
		button3.SetValue(View.VerticalOptionsProperty, LayoutOptions.End);
		button3.SetValue(Element.AutomationIdProperty, "BtnCloseSession-MyProfile");
		grid3.Children.Add(button3);
		border.SetValue(Border.ContentProperty, grid3);
		grid4.Children.Add(border);
		scrollView.Content = grid4;
		grid5.Children.Add(scrollView);
		myProfilePage.SetValue(ContentPage.ContentProperty, grid5);
	}
}
