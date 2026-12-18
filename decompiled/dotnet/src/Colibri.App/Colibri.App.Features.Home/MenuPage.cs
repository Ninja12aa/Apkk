using System;
using System.CodeDom.Compiler;
using System.Windows.Input;
using Colibri.App.ViewModels.Home;
using Microsoft.Maui;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Controls.Internals;
using Microsoft.Maui.Controls.Shapes;
using Microsoft.Maui.Controls.Xaml;
using Microsoft.Maui.Controls.Xaml.Internals;

namespace Colibri.App.Features.Home;

[XamlFilePath("Features/Home/MenuPage.xaml")]
public class MenuPage : BasePage
{
	public MenuPage(MenuPageViewModel vm)
	{
		InitializeComponent();
		HideNavBar();
		BindingContext = vm;
	}

	protected override bool OnBackButtonPressed()
	{
		Dispatcher.Dispatch(() =>
		{
		});
		return true;
	}

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private void InitializeComponent()
	{
		DynamicResourceExtension dynamicResourceExtension = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension2 = new DynamicResourceExtension();
		RowDefinition rowDefinition = new RowDefinition();
		RowDefinition rowDefinition2 = new RowDefinition();
		RowDefinition rowDefinition3 = new RowDefinition();
		RowDefinition rowDefinition4 = new RowDefinition();
		RowDefinition rowDefinition5 = new RowDefinition();
		RowDefinition rowDefinition6 = new RowDefinition();
		RowDefinition rowDefinition7 = new RowDefinition();
		RowDefinition rowDefinition8 = new RowDefinition();
		RowDefinition rowDefinition9 = new RowDefinition();
		RowDefinition rowDefinition10 = new RowDefinition();
		RowDefinition rowDefinition11 = new RowDefinition();
		RowDefinition rowDefinition12 = new RowDefinition();
		RowDefinition rowDefinition13 = new RowDefinition();
		DynamicResourceExtension dynamicResourceExtension3 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension4 = new DynamicResourceExtension();
		Label label = new Label();
		DynamicResourceExtension dynamicResourceExtension5 = new DynamicResourceExtension();
		BoxView boxView = new BoxView();
		BindingExtension bindingExtension = new BindingExtension();
		TapGestureRecognizer tapGestureRecognizer = new TapGestureRecognizer();
		DynamicResourceExtension dynamicResourceExtension6 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension7 = new DynamicResourceExtension();
		Label label2 = new Label();
		string value = "\uf054";
		DynamicResourceExtension dynamicResourceExtension8 = new DynamicResourceExtension();
		Label label3 = new Label();
		Grid grid = new Grid();
		DynamicResourceExtension dynamicResourceExtension9 = new DynamicResourceExtension();
		BoxView boxView2 = new BoxView();
		BindingExtension bindingExtension2 = new BindingExtension();
		BindingExtension bindingExtension3 = new BindingExtension();
		TapGestureRecognizer tapGestureRecognizer2 = new TapGestureRecognizer();
		DynamicResourceExtension dynamicResourceExtension10 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension11 = new DynamicResourceExtension();
		Label label4 = new Label();
		string value2 = "\uf054";
		DynamicResourceExtension dynamicResourceExtension12 = new DynamicResourceExtension();
		Label label5 = new Label();
		Grid grid2 = new Grid();
		BindingExtension bindingExtension4 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension13 = new DynamicResourceExtension();
		BoxView boxView3 = new BoxView();
		BindingExtension bindingExtension5 = new BindingExtension();
		TapGestureRecognizer tapGestureRecognizer3 = new TapGestureRecognizer();
		DynamicResourceExtension dynamicResourceExtension14 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension15 = new DynamicResourceExtension();
		Label label6 = new Label();
		string value3 = "\uf054";
		DynamicResourceExtension dynamicResourceExtension16 = new DynamicResourceExtension();
		Label label7 = new Label();
		Grid grid3 = new Grid();
		DynamicResourceExtension dynamicResourceExtension17 = new DynamicResourceExtension();
		BoxView boxView4 = new BoxView();
		BindingExtension bindingExtension6 = new BindingExtension();
		TapGestureRecognizer tapGestureRecognizer4 = new TapGestureRecognizer();
		DynamicResourceExtension dynamicResourceExtension18 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension19 = new DynamicResourceExtension();
		Label label8 = new Label();
		string value4 = "\uf054";
		DynamicResourceExtension dynamicResourceExtension20 = new DynamicResourceExtension();
		Label label9 = new Label();
		Grid grid4 = new Grid();
		DynamicResourceExtension dynamicResourceExtension21 = new DynamicResourceExtension();
		BoxView boxView5 = new BoxView();
		BindingExtension bindingExtension7 = new BindingExtension();
		BindingExtension bindingExtension8 = new BindingExtension();
		TapGestureRecognizer tapGestureRecognizer5 = new TapGestureRecognizer();
		DynamicResourceExtension dynamicResourceExtension22 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension23 = new DynamicResourceExtension();
		Label label10 = new Label();
		string value5 = "\uf054";
		DynamicResourceExtension dynamicResourceExtension24 = new DynamicResourceExtension();
		Label label11 = new Label();
		Grid grid5 = new Grid();
		BindingExtension bindingExtension9 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension25 = new DynamicResourceExtension();
		BoxView boxView6 = new BoxView();
		DynamicResourceExtension dynamicResourceExtension26 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension27 = new DynamicResourceExtension();
		BindingExtension bindingExtension10 = new BindingExtension();
		Button button = new Button();
		Grid grid6 = new Grid();
		Border border = new Border();
		Grid grid7 = new Grid();
		Grid grid8 = new Grid();
		ScrollView scrollView = new ScrollView();
		Grid grid9 = new Grid();
		MenuPage menuPage;
		NameScope value6 = (NameScope)(NameScope.GetNameScope(menuPage = this) ?? new NameScope());
		NameScope.SetNameScope(menuPage, value6);
		grid9.transientNamescope = value6;
		scrollView.transientNamescope = value6;
		grid8.transientNamescope = value6;
		grid7.transientNamescope = value6;
		border.transientNamescope = value6;
		grid6.transientNamescope = value6;
		label.transientNamescope = value6;
		boxView.transientNamescope = value6;
		grid.transientNamescope = value6;
		tapGestureRecognizer.transientNamescope = value6;
		label2.transientNamescope = value6;
		label3.transientNamescope = value6;
		boxView2.transientNamescope = value6;
		grid2.transientNamescope = value6;
		tapGestureRecognizer2.transientNamescope = value6;
		label4.transientNamescope = value6;
		label5.transientNamescope = value6;
		boxView3.transientNamescope = value6;
		grid3.transientNamescope = value6;
		tapGestureRecognizer3.transientNamescope = value6;
		label6.transientNamescope = value6;
		label7.transientNamescope = value6;
		boxView4.transientNamescope = value6;
		grid4.transientNamescope = value6;
		tapGestureRecognizer4.transientNamescope = value6;
		label8.transientNamescope = value6;
		label9.transientNamescope = value6;
		boxView5.transientNamescope = value6;
		grid5.transientNamescope = value6;
		tapGestureRecognizer5.transientNamescope = value6;
		label10.transientNamescope = value6;
		label11.transientNamescope = value6;
		boxView6.transientNamescope = value6;
		button.transientNamescope = value6;
		dynamicResourceExtension.Key = "Background";
		XamlServiceProvider xamlServiceProvider = new XamlServiceProvider();
		xamlServiceProvider.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(10, 8)));
		DynamicResource dynamicResource = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension).ProvideValue((IServiceProvider)xamlServiceProvider);
		((IDynamicResourceHandler)menuPage).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource.Key);
		scrollView.SetValue(ScrollView.PaddingProperty, new Thickness(0.0));
		grid8.SetValue(Grid.RowSpacingProperty, 25.0);
		grid8.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star)));
		grid8.SetValue(Element.AutomationIdProperty, "ProfileMenuPage");
		grid7.SetValue(Grid.RowProperty, 1);
		dynamicResourceExtension2.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider2 = new XamlServiceProvider();
		xamlServiceProvider2.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(19, 43)));
		DynamicResource dynamicResource2 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension2).ProvideValue((IServiceProvider)xamlServiceProvider2);
		((IDynamicResourceHandler)border).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource2.Key);
		border.SetValue(View.MarginProperty, new Thickness(18.0));
		border.SetValue(Border.PaddingProperty, new Thickness(20.0));
		border.SetValue(Border.StrokeShapeProperty, new RoundRectangle
		{
			CornerRadius = new CornerRadius(8.0, 8.0, 8.0, 8.0)
		});
		grid6.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Auto), new ColumnDefinition(GridLength.Star)));
		rowDefinition.SetValue(RowDefinition.HeightProperty, GridLength.Auto);
		((DefinitionCollection<RowDefinition>)grid6.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition);
		rowDefinition2.SetValue(RowDefinition.HeightProperty, GridLength.Auto);
		((DefinitionCollection<RowDefinition>)grid6.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition2);
		rowDefinition3.SetValue(RowDefinition.HeightProperty, GridLength.Auto);
		((DefinitionCollection<RowDefinition>)grid6.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition3);
		rowDefinition4.SetValue(RowDefinition.HeightProperty, GridLength.Auto);
		((DefinitionCollection<RowDefinition>)grid6.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition4);
		rowDefinition5.SetValue(RowDefinition.HeightProperty, GridLength.Auto);
		((DefinitionCollection<RowDefinition>)grid6.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition5);
		rowDefinition6.SetValue(RowDefinition.HeightProperty, GridLength.Auto);
		((DefinitionCollection<RowDefinition>)grid6.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition6);
		rowDefinition7.SetValue(RowDefinition.HeightProperty, GridLength.Auto);
		((DefinitionCollection<RowDefinition>)grid6.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition7);
		rowDefinition8.SetValue(RowDefinition.HeightProperty, GridLength.Auto);
		((DefinitionCollection<RowDefinition>)grid6.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition8);
		rowDefinition9.SetValue(RowDefinition.HeightProperty, GridLength.Auto);
		((DefinitionCollection<RowDefinition>)grid6.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition9);
		rowDefinition10.SetValue(RowDefinition.HeightProperty, GridLength.Auto);
		((DefinitionCollection<RowDefinition>)grid6.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition10);
		rowDefinition11.SetValue(RowDefinition.HeightProperty, GridLength.Auto);
		((DefinitionCollection<RowDefinition>)grid6.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition11);
		rowDefinition12.SetValue(RowDefinition.HeightProperty, GridLength.Auto);
		((DefinitionCollection<RowDefinition>)grid6.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition12);
		rowDefinition13.SetValue(RowDefinition.HeightProperty, GridLength.Star);
		((DefinitionCollection<RowDefinition>)grid6.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition13);
		label.SetValue(Grid.RowProperty, 0);
		label.SetValue(Grid.ColumnSpanProperty, 2);
		dynamicResourceExtension3.Key = "TBTP";
		XamlServiceProvider xamlServiceProvider3 = new XamlServiceProvider();
		xamlServiceProvider3.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(42, 57)));
		DynamicResource dynamicResource3 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension3).ProvideValue((IServiceProvider)xamlServiceProvider3);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextProperty, dynamicResource3.Key);
		label.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Center);
		label.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		label.SetValue(View.MarginProperty, new Thickness(0.0, 20.0));
		dynamicResourceExtension4.Key = "Default80";
		XamlServiceProvider xamlServiceProvider4 = new XamlServiceProvider();
		xamlServiceProvider4.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(46, 57)));
		DynamicResource dynamicResource4 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension4).ProvideValue((IServiceProvider)xamlServiceProvider4);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextColorProperty, dynamicResource4.Key);
		label.SetValue(Label.FontSizeProperty, 20.0);
		label.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label.SetValue(Element.AutomationIdProperty, "LblProfile-Profile");
		grid6.Children.Add(label);
		boxView.SetValue(Grid.RowProperty, 1);
		boxView.SetValue(Grid.ColumnSpanProperty, 2);
		dynamicResourceExtension5.Key = "LineStyle";
		XamlServiceProvider xamlServiceProvider5 = new XamlServiceProvider();
		xamlServiceProvider5.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(53, 57)));
		DynamicResource dynamicResource5 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension5).ProvideValue((IServiceProvider)xamlServiceProvider5);
		((IDynamicResourceHandler)boxView).SetDynamicResource(VisualElement.StyleProperty, dynamicResource5.Key);
		boxView.SetValue(View.MarginProperty, new Thickness(1.0));
		grid6.Children.Add(boxView);
		grid.SetValue(Grid.RowProperty, 2);
		grid.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Auto), new ColumnDefinition(GridLength.Star)));
		grid.SetValue(Grid.ColumnSpanProperty, 2);
		bindingExtension.Path = "OptionCommand";
		bindingExtension.TypedBinding = new TypedBinding<MenuPageViewModel, ICommand>((MenuPageViewModel P_0) => (P_0 != null) ? (P_0.OptionCommand, true) : default((ICommand, bool)), null, new Tuple<Func<MenuPageViewModel, object>, string>[1]
		{
			new Tuple<Func<MenuPageViewModel, object>, string>((MenuPageViewModel P_0) => P_0, "OptionCommand")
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
		tapGestureRecognizer.SetBinding(TapGestureRecognizer.CommandProperty, typedBinding);
		tapGestureRecognizer.SetValue(TapGestureRecognizer.CommandParameterProperty, "0");
		grid.GestureRecognizers.Add(tapGestureRecognizer);
		label2.SetValue(Grid.ColumnProperty, 0);
		dynamicResourceExtension6.Key = "LBTPD";
		XamlServiceProvider xamlServiceProvider6 = new XamlServiceProvider();
		xamlServiceProvider6.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(60, 64)));
		DynamicResource dynamicResource6 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension6).ProvideValue((IServiceProvider)xamlServiceProvider6);
		((IDynamicResourceHandler)label2).SetDynamicResource(Label.TextProperty, dynamicResource6.Key);
		label2.SetValue(Label.FontSizeProperty, 16.0);
		label2.SetValue(Label.PaddingProperty, new Thickness(0.0, 20.0, 20.0, 20.0));
		dynamicResourceExtension7.Key = "Default100";
		XamlServiceProvider xamlServiceProvider7 = new XamlServiceProvider();
		xamlServiceProvider7.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(63, 64)));
		DynamicResource dynamicResource7 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension7).ProvideValue((IServiceProvider)xamlServiceProvider7);
		((IDynamicResourceHandler)label2).SetDynamicResource(Label.TextColorProperty, dynamicResource7.Key);
		label2.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
		label2.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		label2.SetValue(Element.AutomationIdProperty, "LblPersonalInfo-Profile");
		grid.Children.Add(label2);
		label3.SetValue(Grid.ColumnProperty, 1);
		label3.SetValue(Label.PaddingProperty, new Thickness(10.0, 20.0));
		label3.SetValue(Label.TextProperty, value);
		label3.SetValue(Label.FontFamilyProperty, "FASolid");
		label3.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		dynamicResourceExtension8.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider8 = new XamlServiceProvider();
		xamlServiceProvider8.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(72, 64)));
		DynamicResource dynamicResource8 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension8).ProvideValue((IServiceProvider)xamlServiceProvider8);
		((IDynamicResourceHandler)label3).SetDynamicResource(Label.TextColorProperty, dynamicResource8.Key);
		label3.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Center);
		label3.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		label3.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.End);
		label3.SetValue(View.HorizontalOptionsProperty, LayoutOptions.End);
		label3.SetValue(Label.FontSizeProperty, 16.0);
		label3.SetValue(Element.AutomationIdProperty, "LblActionPersonalInfo-Profile");
		grid.Children.Add(label3);
		grid6.Children.Add(grid);
		boxView2.SetValue(Grid.RowProperty, 3);
		boxView2.SetValue(Grid.ColumnSpanProperty, 2);
		dynamicResourceExtension9.Key = "LineStyle";
		XamlServiceProvider xamlServiceProvider9 = new XamlServiceProvider();
		xamlServiceProvider9.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(88, 57)));
		DynamicResource dynamicResource9 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension9).ProvideValue((IServiceProvider)xamlServiceProvider9);
		((IDynamicResourceHandler)boxView2).SetDynamicResource(VisualElement.StyleProperty, dynamicResource9.Key);
		boxView2.SetValue(View.MarginProperty, new Thickness(1.0));
		grid6.Children.Add(boxView2);
		grid2.SetValue(Grid.RowProperty, 4);
		grid2.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Auto), new ColumnDefinition(GridLength.Star)));
		bindingExtension2.Path = "IsVisibleSecurity";
		bindingExtension2.TypedBinding = new TypedBinding<MenuPageViewModel, bool>((MenuPageViewModel P_0) => (P_0 != null) ? (P_0.IsVisibleSecurity, true) : default((bool, bool)), (MenuPageViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.IsVisibleSecurity = P_1;
			}
		}, new Tuple<Func<MenuPageViewModel, object>, string>[1]
		{
			new Tuple<Func<MenuPageViewModel, object>, string>((MenuPageViewModel P_0) => P_0, "IsVisibleSecurity")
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
		grid2.SetBinding(VisualElement.IsVisibleProperty, typedBinding2);
		grid2.SetValue(Grid.ColumnSpanProperty, 2);
		bindingExtension3.Path = "OptionCommand";
		bindingExtension3.TypedBinding = new TypedBinding<MenuPageViewModel, ICommand>((MenuPageViewModel P_0) => (P_0 != null) ? (P_0.OptionCommand, true) : default((ICommand, bool)), null, new Tuple<Func<MenuPageViewModel, object>, string>[1]
		{
			new Tuple<Func<MenuPageViewModel, object>, string>((MenuPageViewModel P_0) => P_0, "OptionCommand")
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
		tapGestureRecognizer2.SetBinding(TapGestureRecognizer.CommandProperty, typedBinding3);
		tapGestureRecognizer2.SetValue(TapGestureRecognizer.CommandParameterProperty, "5");
		grid2.GestureRecognizers.Add(tapGestureRecognizer2);
		label4.SetValue(Grid.ColumnProperty, 0);
		dynamicResourceExtension10.Key = "LBL_OP_SECURITY";
		XamlServiceProvider xamlServiceProvider10 = new XamlServiceProvider();
		xamlServiceProvider10.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(96, 64)));
		DynamicResource dynamicResource10 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension10).ProvideValue((IServiceProvider)xamlServiceProvider10);
		((IDynamicResourceHandler)label4).SetDynamicResource(Label.TextProperty, dynamicResource10.Key);
		label4.SetValue(Label.FontSizeProperty, 16.0);
		label4.SetValue(Label.PaddingProperty, new Thickness(0.0, 20.0, 20.0, 20.0));
		dynamicResourceExtension11.Key = "Default100";
		XamlServiceProvider xamlServiceProvider11 = new XamlServiceProvider();
		xamlServiceProvider11.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(99, 64)));
		DynamicResource dynamicResource11 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension11).ProvideValue((IServiceProvider)xamlServiceProvider11);
		((IDynamicResourceHandler)label4).SetDynamicResource(Label.TextColorProperty, dynamicResource11.Key);
		label4.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
		label4.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		label4.SetValue(Element.AutomationIdProperty, "LblSecurity-Profile");
		grid2.Children.Add(label4);
		label5.SetValue(Grid.ColumnProperty, 1);
		label5.SetValue(Label.PaddingProperty, new Thickness(10.0, 20.0));
		label5.SetValue(Label.TextProperty, value2);
		label5.SetValue(Label.FontFamilyProperty, "FASolid");
		label5.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		dynamicResourceExtension12.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider12 = new XamlServiceProvider();
		xamlServiceProvider12.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(108, 64)));
		DynamicResource dynamicResource12 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension12).ProvideValue((IServiceProvider)xamlServiceProvider12);
		((IDynamicResourceHandler)label5).SetDynamicResource(Label.TextColorProperty, dynamicResource12.Key);
		label5.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Center);
		label5.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		label5.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.End);
		label5.SetValue(View.HorizontalOptionsProperty, LayoutOptions.End);
		label5.SetValue(Label.FontSizeProperty, 16.0);
		label5.SetValue(Element.AutomationIdProperty, "LblActionSecurity-Profile");
		grid2.Children.Add(label5);
		grid6.Children.Add(grid2);
		boxView3.SetValue(Grid.RowProperty, 5);
		boxView3.SetValue(Grid.ColumnSpanProperty, 2);
		bindingExtension4.Path = "IsVisibleSecurity";
		bindingExtension4.TypedBinding = new TypedBinding<MenuPageViewModel, bool>((MenuPageViewModel P_0) => (P_0 != null) ? (P_0.IsVisibleSecurity, true) : default((bool, bool)), (MenuPageViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.IsVisibleSecurity = P_1;
			}
		}, new Tuple<Func<MenuPageViewModel, object>, string>[1]
		{
			new Tuple<Func<MenuPageViewModel, object>, string>((MenuPageViewModel P_0) => P_0, "IsVisibleSecurity")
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
		boxView3.SetBinding(VisualElement.IsVisibleProperty, typedBinding4);
		dynamicResourceExtension13.Key = "LineStyle";
		XamlServiceProvider xamlServiceProvider13 = new XamlServiceProvider();
		xamlServiceProvider13.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(125, 57)));
		DynamicResource dynamicResource13 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension13).ProvideValue((IServiceProvider)xamlServiceProvider13);
		((IDynamicResourceHandler)boxView3).SetDynamicResource(VisualElement.StyleProperty, dynamicResource13.Key);
		boxView3.SetValue(View.MarginProperty, new Thickness(1.0));
		grid6.Children.Add(boxView3);
		grid3.SetValue(Grid.RowProperty, 6);
		grid3.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Auto), new ColumnDefinition(GridLength.Star)));
		grid3.SetValue(Grid.ColumnSpanProperty, 2);
		bindingExtension5.Path = "OptionCommand";
		bindingExtension5.TypedBinding = new TypedBinding<MenuPageViewModel, ICommand>((MenuPageViewModel P_0) => (P_0 != null) ? (P_0.OptionCommand, true) : default((ICommand, bool)), null, new Tuple<Func<MenuPageViewModel, object>, string>[1]
		{
			new Tuple<Func<MenuPageViewModel, object>, string>((MenuPageViewModel P_0) => P_0, "OptionCommand")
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
		tapGestureRecognizer3.SetBinding(TapGestureRecognizer.CommandProperty, typedBinding5);
		tapGestureRecognizer3.SetValue(TapGestureRecognizer.CommandParameterProperty, "1");
		grid3.GestureRecognizers.Add(tapGestureRecognizer3);
		label6.SetValue(Grid.ColumnProperty, 0);
		dynamicResourceExtension14.Key = "LBTTC";
		XamlServiceProvider xamlServiceProvider14 = new XamlServiceProvider();
		xamlServiceProvider14.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(132, 64)));
		DynamicResource dynamicResource14 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension14).ProvideValue((IServiceProvider)xamlServiceProvider14);
		((IDynamicResourceHandler)label6).SetDynamicResource(Label.TextProperty, dynamicResource14.Key);
		label6.SetValue(Label.FontSizeProperty, 16.0);
		label6.SetValue(Label.PaddingProperty, new Thickness(0.0, 20.0));
		dynamicResourceExtension15.Key = "Default100";
		XamlServiceProvider xamlServiceProvider15 = new XamlServiceProvider();
		xamlServiceProvider15.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(135, 64)));
		DynamicResource dynamicResource15 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension15).ProvideValue((IServiceProvider)xamlServiceProvider15);
		((IDynamicResourceHandler)label6).SetDynamicResource(Label.TextColorProperty, dynamicResource15.Key);
		label6.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		label6.SetValue(Element.AutomationIdProperty, "LblTyC-Profile");
		grid3.Children.Add(label6);
		label7.SetValue(Grid.ColumnProperty, 1);
		label7.SetValue(Label.PaddingProperty, new Thickness(10.0, 20.0));
		label7.SetValue(Label.TextProperty, value3);
		label7.SetValue(Label.FontFamilyProperty, "FASolid");
		label7.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		dynamicResourceExtension16.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider16 = new XamlServiceProvider();
		xamlServiceProvider16.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(143, 64)));
		DynamicResource dynamicResource16 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension16).ProvideValue((IServiceProvider)xamlServiceProvider16);
		((IDynamicResourceHandler)label7).SetDynamicResource(Label.TextColorProperty, dynamicResource16.Key);
		label7.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		label7.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.End);
		label7.SetValue(View.HorizontalOptionsProperty, LayoutOptions.End);
		label7.SetValue(Label.FontSizeProperty, 16.0);
		label7.SetValue(Element.AutomationIdProperty, "LblActionTyC-Profile");
		grid3.Children.Add(label7);
		grid6.Children.Add(grid3);
		boxView4.SetValue(Grid.RowProperty, 7);
		boxView4.SetValue(Grid.ColumnSpanProperty, 2);
		dynamicResourceExtension17.Key = "LineStyle";
		XamlServiceProvider xamlServiceProvider17 = new XamlServiceProvider();
		xamlServiceProvider17.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(158, 57)));
		DynamicResource dynamicResource17 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension17).ProvideValue((IServiceProvider)xamlServiceProvider17);
		((IDynamicResourceHandler)boxView4).SetDynamicResource(VisualElement.StyleProperty, dynamicResource17.Key);
		boxView4.SetValue(View.MarginProperty, new Thickness(1.0));
		grid6.Children.Add(boxView4);
		grid4.SetValue(Grid.RowProperty, 8);
		grid4.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Auto), new ColumnDefinition(GridLength.Star)));
		grid4.SetValue(Grid.ColumnSpanProperty, 2);
		bindingExtension6.Path = "OptionCommand";
		bindingExtension6.TypedBinding = new TypedBinding<MenuPageViewModel, ICommand>((MenuPageViewModel P_0) => (P_0 != null) ? (P_0.OptionCommand, true) : default((ICommand, bool)), null, new Tuple<Func<MenuPageViewModel, object>, string>[1]
		{
			new Tuple<Func<MenuPageViewModel, object>, string>((MenuPageViewModel P_0) => P_0, "OptionCommand")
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
		tapGestureRecognizer4.SetBinding(TapGestureRecognizer.CommandProperty, typedBinding6);
		tapGestureRecognizer4.SetValue(TapGestureRecognizer.CommandParameterProperty, "2");
		grid4.GestureRecognizers.Add(tapGestureRecognizer4);
		label8.SetValue(Grid.ColumnProperty, 0);
		dynamicResourceExtension18.Key = "LBTHS";
		XamlServiceProvider xamlServiceProvider18 = new XamlServiceProvider();
		xamlServiceProvider18.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(165, 64)));
		DynamicResource dynamicResource18 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension18).ProvideValue((IServiceProvider)xamlServiceProvider18);
		((IDynamicResourceHandler)label8).SetDynamicResource(Label.TextProperty, dynamicResource18.Key);
		label8.SetValue(Label.FontSizeProperty, 16.0);
		label8.SetValue(Label.PaddingProperty, new Thickness(0.0, 20.0));
		dynamicResourceExtension19.Key = "Default100";
		XamlServiceProvider xamlServiceProvider19 = new XamlServiceProvider();
		xamlServiceProvider19.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(168, 64)));
		DynamicResource dynamicResource19 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension19).ProvideValue((IServiceProvider)xamlServiceProvider19);
		((IDynamicResourceHandler)label8).SetDynamicResource(Label.TextColorProperty, dynamicResource19.Key);
		label8.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		label8.SetValue(Element.AutomationIdProperty, "LblAyuda-Profile");
		grid4.Children.Add(label8);
		label9.SetValue(Grid.ColumnProperty, 1);
		label9.SetValue(Label.PaddingProperty, new Thickness(10.0, 20.0));
		label9.SetValue(Label.TextProperty, value4);
		label9.SetValue(Label.FontFamilyProperty, "FASolid");
		label9.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		dynamicResourceExtension20.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider20 = new XamlServiceProvider();
		xamlServiceProvider20.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(176, 64)));
		DynamicResource dynamicResource20 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension20).ProvideValue((IServiceProvider)xamlServiceProvider20);
		((IDynamicResourceHandler)label9).SetDynamicResource(Label.TextColorProperty, dynamicResource20.Key);
		label9.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		label9.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.End);
		label9.SetValue(View.HorizontalOptionsProperty, LayoutOptions.End);
		label9.SetValue(Label.FontSizeProperty, 16.0);
		label9.SetValue(Element.AutomationIdProperty, "LblActionHelp-Profile");
		grid4.Children.Add(label9);
		grid6.Children.Add(grid4);
		boxView5.SetValue(Grid.RowProperty, 9);
		boxView5.SetValue(Grid.ColumnSpanProperty, 2);
		dynamicResourceExtension21.Key = "LineStyle";
		XamlServiceProvider xamlServiceProvider21 = new XamlServiceProvider();
		xamlServiceProvider21.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(191, 57)));
		DynamicResource dynamicResource21 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension21).ProvideValue((IServiceProvider)xamlServiceProvider21);
		((IDynamicResourceHandler)boxView5).SetDynamicResource(VisualElement.StyleProperty, dynamicResource21.Key);
		boxView5.SetValue(View.MarginProperty, new Thickness(1.0));
		grid6.Children.Add(boxView5);
		grid5.SetValue(Grid.RowProperty, 10);
		grid5.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Auto), new ColumnDefinition(GridLength.Star)));
		bindingExtension7.Path = "IsVisibleChatIntercom";
		bindingExtension7.TypedBinding = new TypedBinding<MenuPageViewModel, bool>((MenuPageViewModel P_0) => (P_0 != null) ? (P_0.IsVisibleChatIntercom, true) : default((bool, bool)), (MenuPageViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.IsVisibleChatIntercom = P_1;
			}
		}, new Tuple<Func<MenuPageViewModel, object>, string>[1]
		{
			new Tuple<Func<MenuPageViewModel, object>, string>((MenuPageViewModel P_0) => P_0, "IsVisibleChatIntercom")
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
		grid5.SetBinding(VisualElement.IsVisibleProperty, typedBinding7);
		grid5.SetValue(Grid.ColumnSpanProperty, 2);
		bindingExtension8.Path = "OptionCommand";
		bindingExtension8.TypedBinding = new TypedBinding<MenuPageViewModel, ICommand>((MenuPageViewModel P_0) => (P_0 != null) ? (P_0.OptionCommand, true) : default((ICommand, bool)), null, new Tuple<Func<MenuPageViewModel, object>, string>[1]
		{
			new Tuple<Func<MenuPageViewModel, object>, string>((MenuPageViewModel P_0) => P_0, "OptionCommand")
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
		tapGestureRecognizer5.SetBinding(TapGestureRecognizer.CommandProperty, typedBinding8);
		tapGestureRecognizer5.SetValue(TapGestureRecognizer.CommandParameterProperty, "4");
		grid5.GestureRecognizers.Add(tapGestureRecognizer5);
		label10.SetValue(Grid.ColumnProperty, 0);
		dynamicResourceExtension22.Key = "LBTCH";
		XamlServiceProvider xamlServiceProvider22 = new XamlServiceProvider();
		xamlServiceProvider22.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(199, 64)));
		DynamicResource dynamicResource22 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension22).ProvideValue((IServiceProvider)xamlServiceProvider22);
		((IDynamicResourceHandler)label10).SetDynamicResource(Label.TextProperty, dynamicResource22.Key);
		label10.SetValue(Label.FontSizeProperty, 16.0);
		label10.SetValue(Label.PaddingProperty, new Thickness(0.0, 20.0));
		dynamicResourceExtension23.Key = "Default100";
		XamlServiceProvider xamlServiceProvider23 = new XamlServiceProvider();
		xamlServiceProvider23.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(202, 64)));
		DynamicResource dynamicResource23 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension23).ProvideValue((IServiceProvider)xamlServiceProvider23);
		((IDynamicResourceHandler)label10).SetDynamicResource(Label.TextColorProperty, dynamicResource23.Key);
		label10.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		label10.SetValue(Element.AutomationIdProperty, "LblChatIntercom");
		grid5.Children.Add(label10);
		label11.SetValue(Grid.ColumnProperty, 1);
		label11.SetValue(Label.PaddingProperty, new Thickness(10.0, 20.0));
		label11.SetValue(Label.TextProperty, value5);
		label11.SetValue(Label.FontFamilyProperty, "FASolid");
		label11.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		dynamicResourceExtension24.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider24 = new XamlServiceProvider();
		xamlServiceProvider24.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(210, 64)));
		DynamicResource dynamicResource24 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension24).ProvideValue((IServiceProvider)xamlServiceProvider24);
		((IDynamicResourceHandler)label11).SetDynamicResource(Label.TextColorProperty, dynamicResource24.Key);
		label11.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		label11.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.End);
		label11.SetValue(View.HorizontalOptionsProperty, LayoutOptions.End);
		label11.SetValue(Label.FontSizeProperty, 16.0);
		label11.SetValue(Element.AutomationIdProperty, "LblChatIntercomIcon");
		grid5.Children.Add(label11);
		grid6.Children.Add(grid5);
		boxView6.SetValue(Grid.RowProperty, 11);
		bindingExtension9.Path = "IsVisibleChatIntercom";
		bindingExtension9.TypedBinding = new TypedBinding<MenuPageViewModel, bool>((MenuPageViewModel P_0) => (P_0 != null) ? (P_0.IsVisibleChatIntercom, true) : default((bool, bool)), (MenuPageViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.IsVisibleChatIntercom = P_1;
			}
		}, new Tuple<Func<MenuPageViewModel, object>, string>[1]
		{
			new Tuple<Func<MenuPageViewModel, object>, string>((MenuPageViewModel P_0) => P_0, "IsVisibleChatIntercom")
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
		boxView6.SetBinding(VisualElement.IsVisibleProperty, typedBinding9);
		boxView6.SetValue(Grid.ColumnSpanProperty, 2);
		dynamicResourceExtension25.Key = "LineStyle";
		XamlServiceProvider xamlServiceProvider25 = new XamlServiceProvider();
		xamlServiceProvider25.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(226, 57)));
		DynamicResource dynamicResource25 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension25).ProvideValue((IServiceProvider)xamlServiceProvider25);
		((IDynamicResourceHandler)boxView6).SetDynamicResource(VisualElement.StyleProperty, dynamicResource25.Key);
		boxView6.SetValue(View.MarginProperty, new Thickness(1.0));
		grid6.Children.Add(boxView6);
		button.SetValue(Grid.RowProperty, 12);
		button.SetValue(Grid.ColumnSpanProperty, 2);
		button.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		dynamicResourceExtension26.Key = "PrimaryButtonStyle";
		XamlServiceProvider xamlServiceProvider26 = new XamlServiceProvider();
		xamlServiceProvider26.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(232, 57)));
		DynamicResource dynamicResource26 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension26).ProvideValue((IServiceProvider)xamlServiceProvider26);
		((IDynamicResourceHandler)button).SetDynamicResource(VisualElement.StyleProperty, dynamicResource26.Key);
		dynamicResourceExtension27.Key = "BNTCS";
		XamlServiceProvider xamlServiceProvider27 = new XamlServiceProvider();
		xamlServiceProvider27.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(233, 57)));
		DynamicResource dynamicResource27 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension27).ProvideValue((IServiceProvider)xamlServiceProvider27);
		((IDynamicResourceHandler)button).SetDynamicResource(Button.TextProperty, dynamicResource27.Key);
		bindingExtension10.Path = "OptionCommand";
		bindingExtension10.TypedBinding = new TypedBinding<MenuPageViewModel, ICommand>((MenuPageViewModel P_0) => (P_0 != null) ? (P_0.OptionCommand, true) : default((ICommand, bool)), null, new Tuple<Func<MenuPageViewModel, object>, string>[1]
		{
			new Tuple<Func<MenuPageViewModel, object>, string>((MenuPageViewModel P_0) => P_0, "OptionCommand")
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
		button.SetBinding(Button.CommandProperty, typedBinding10);
		button.SetValue(Button.CommandParameterProperty, "3");
		button.SetValue(View.VerticalOptionsProperty, LayoutOptions.End);
		grid6.Children.Add(button);
		border.SetValue(Border.ContentProperty, grid6);
		grid7.Children.Add(border);
		grid8.Children.Add(grid7);
		scrollView.Content = grid8;
		grid9.Children.Add(scrollView);
		menuPage.SetValue(ContentPage.ContentProperty, grid9);
	}
}
