using System;
using System.CodeDom.Compiler;
using System.Diagnostics.CodeAnalysis;
using Colibri.App.ViewModels.Profile.UserInfo;
using CommunityToolkit.Mvvm.Input;
using Microsoft.Maui;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Controls.Internals;
using Microsoft.Maui.Controls.Shapes;
using Microsoft.Maui.Controls.Xaml;
using Microsoft.Maui.Controls.Xaml.Internals;

namespace Colibri.App.Features.Profile.UserInfo;

[XamlFilePath("Features/Profile/UserInfo/ConfirmUserDataPage.xaml")]
public class ConfirmUserDataPage : BasePage
{
	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private CheckBox CheckBox;

	public ConfirmUserDataPage(ConfirmUserDataViewModel vm)
	{
		InitializeComponent();
		BindingContext = vm;
	}

	protected override bool OnBackButtonPressed()
	{
		return true;
	}

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	[MemberNotNull("CheckBox")]
	private void InitializeComponent()
	{
		DynamicResourceExtension dynamicResourceExtension = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension2 = new DynamicResourceExtension();
		string value = "\uf05a";
		DynamicResourceExtension dynamicResourceExtension3 = new DynamicResourceExtension();
		Label label = new Label();
		DynamicResourceExtension dynamicResourceExtension4 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension5 = new DynamicResourceExtension();
		Label label2 = new Label();
		Grid grid = new Grid();
		DynamicResourceExtension dynamicResourceExtension6 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension7 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension8 = new DynamicResourceExtension();
		Label label3 = new Label();
		DynamicResourceExtension dynamicResourceExtension9 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension10 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension11 = new DynamicResourceExtension();
		Label label4 = new Label();
		BindingExtension bindingExtension = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension12 = new DynamicResourceExtension();
		Label label5 = new Label();
		Grid grid2 = new Grid();
		Border border = new Border();
		DynamicResourceExtension dynamicResourceExtension13 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension14 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension15 = new DynamicResourceExtension();
		Label label6 = new Label();
		BindingExtension bindingExtension2 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension16 = new DynamicResourceExtension();
		Label label7 = new Label();
		Grid grid3 = new Grid();
		Border border2 = new Border();
		DynamicResourceExtension dynamicResourceExtension17 = new DynamicResourceExtension();
		string value2 = "\uf05a";
		DynamicResourceExtension dynamicResourceExtension18 = new DynamicResourceExtension();
		Label label8 = new Label();
		DynamicResourceExtension dynamicResourceExtension19 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension20 = new DynamicResourceExtension();
		Label label9 = new Label();
		Grid grid4 = new Grid();
		Border border3 = new Border();
		BindingExtension bindingExtension3 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension21 = new DynamicResourceExtension();
		CheckBox checkBox = new CheckBox();
		DynamicResourceExtension dynamicResourceExtension22 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension23 = new DynamicResourceExtension();
		Label label10 = new Label();
		Grid grid5 = new Grid();
		VerticalStackLayout verticalStackLayout = new VerticalStackLayout();
		DynamicResourceExtension dynamicResourceExtension24 = new DynamicResourceExtension();
		BindingExtension bindingExtension4 = new BindingExtension();
		BindingExtension bindingExtension5 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension25 = new DynamicResourceExtension();
		Button button = new Button();
		DynamicResourceExtension dynamicResourceExtension26 = new DynamicResourceExtension();
		BindingExtension bindingExtension6 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension27 = new DynamicResourceExtension();
		Button button2 = new Button();
		VerticalStackLayout verticalStackLayout2 = new VerticalStackLayout();
		Grid grid6 = new Grid();
		Grid grid7 = new Grid();
		ConfirmUserDataPage confirmUserDataPage;
		NameScope nameScope = (NameScope)(NameScope.GetNameScope(confirmUserDataPage = this) ?? new NameScope());
		NameScope.SetNameScope(confirmUserDataPage, nameScope);
		grid7.transientNamescope = nameScope;
		grid.transientNamescope = nameScope;
		label.transientNamescope = nameScope;
		label2.transientNamescope = nameScope;
		grid6.transientNamescope = nameScope;
		verticalStackLayout.transientNamescope = nameScope;
		label3.transientNamescope = nameScope;
		border.transientNamescope = nameScope;
		grid2.transientNamescope = nameScope;
		label4.transientNamescope = nameScope;
		label5.transientNamescope = nameScope;
		border2.transientNamescope = nameScope;
		grid3.transientNamescope = nameScope;
		label6.transientNamescope = nameScope;
		label7.transientNamescope = nameScope;
		border3.transientNamescope = nameScope;
		grid4.transientNamescope = nameScope;
		label8.transientNamescope = nameScope;
		label9.transientNamescope = nameScope;
		grid5.transientNamescope = nameScope;
		checkBox.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("CheckBox", (object)checkBox);
		if (checkBox.StyleId == null)
		{
			checkBox.StyleId = "CheckBox";
		}
		label10.transientNamescope = nameScope;
		verticalStackLayout2.transientNamescope = nameScope;
		button.transientNamescope = nameScope;
		button2.transientNamescope = nameScope;
		CheckBox = checkBox;
		dynamicResourceExtension.Key = "Background";
		XamlServiceProvider xamlServiceProvider = new XamlServiceProvider();
		xamlServiceProvider.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(10, 5)));
		DynamicResource dynamicResource = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension).ProvideValue((IServiceProvider)xamlServiceProvider);
		((IDynamicResourceHandler)confirmUserDataPage).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource.Key);
		grid7.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star)));
		dynamicResourceExtension2.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider2 = new XamlServiceProvider();
		xamlServiceProvider2.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(13, 9)));
		DynamicResource dynamicResource2 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension2).ProvideValue((IServiceProvider)xamlServiceProvider2);
		((IDynamicResourceHandler)grid7).SetDynamicResource(VisualElement.BackgroundProperty, dynamicResource2.Key);
		grid7.SetValue(Microsoft.Maui.Controls.Layout.PaddingProperty, new Thickness(0.0, 20.0, 0.0, 0.0));
		grid.SetValue(Grid.RowProperty, 0);
		grid.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Star)));
		grid.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto)));
		grid.SetValue(View.MarginProperty, new Thickness(0.0, 20.0));
		label.SetValue(Label.TextProperty, value);
		dynamicResourceExtension3.Key = "Primary50";
		XamlServiceProvider xamlServiceProvider3 = new XamlServiceProvider();
		xamlServiceProvider3.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(24, 17)));
		DynamicResource dynamicResource3 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension3).ProvideValue((IServiceProvider)xamlServiceProvider3);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextColorProperty, dynamicResource3.Key);
		label.SetValue(Label.FontFamilyProperty, "FASolid");
		label.SetValue(Label.FontSizeProperty, 40.0);
		label.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		grid.Children.Add(label);
		label2.SetValue(Grid.RowProperty, 1);
		dynamicResourceExtension4.Key = "LBL_TL_CONFIRM_DATA";
		XamlServiceProvider xamlServiceProvider4 = new XamlServiceProvider();
		xamlServiceProvider4.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(31, 17)));
		DynamicResource dynamicResource4 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension4).ProvideValue((IServiceProvider)xamlServiceProvider4);
		((IDynamicResourceHandler)label2).SetDynamicResource(Label.TextProperty, dynamicResource4.Key);
		dynamicResourceExtension5.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider5 = new XamlServiceProvider();
		xamlServiceProvider5.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(32, 17)));
		DynamicResource dynamicResource5 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension5).ProvideValue((IServiceProvider)xamlServiceProvider5);
		((IDynamicResourceHandler)label2).SetDynamicResource(Label.TextColorProperty, dynamicResource5.Key);
		label2.SetValue(Label.FontSizeProperty, 20.0);
		label2.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label2.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		label2.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		grid.Children.Add(label2);
		grid7.Children.Add(grid);
		grid6.SetValue(Grid.RowProperty, 1);
		grid6.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Star), new RowDefinition(GridLength.Auto)));
		dynamicResourceExtension6.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider6 = new XamlServiceProvider();
		xamlServiceProvider6.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(42, 13)));
		DynamicResource dynamicResource6 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension6).ProvideValue((IServiceProvider)xamlServiceProvider6);
		((IDynamicResourceHandler)grid6).SetDynamicResource(VisualElement.BackgroundProperty, dynamicResource6.Key);
		grid6.SetValue(View.MarginProperty, new Thickness(20.0));
		dynamicResourceExtension7.Key = "LBL_ST_CONFIRM_DATA_DESC";
		XamlServiceProvider xamlServiceProvider7 = new XamlServiceProvider();
		xamlServiceProvider7.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(47, 21)));
		DynamicResource dynamicResource7 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension7).ProvideValue((IServiceProvider)xamlServiceProvider7);
		((IDynamicResourceHandler)label3).SetDynamicResource(Label.TextProperty, dynamicResource7.Key);
		dynamicResourceExtension8.Key = "Default80";
		XamlServiceProvider xamlServiceProvider8 = new XamlServiceProvider();
		xamlServiceProvider8.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(48, 21)));
		DynamicResource dynamicResource8 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension8).ProvideValue((IServiceProvider)xamlServiceProvider8);
		((IDynamicResourceHandler)label3).SetDynamicResource(Label.TextColorProperty, dynamicResource8.Key);
		label3.SetValue(Label.FontSizeProperty, 16.0);
		label3.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label3.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Start);
		verticalStackLayout.Children.Add(label3);
		dynamicResourceExtension9.Key = "Primary10";
		XamlServiceProvider xamlServiceProvider9 = new XamlServiceProvider();
		xamlServiceProvider9.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(54, 21)));
		DynamicResource dynamicResource9 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension9).ProvideValue((IServiceProvider)xamlServiceProvider9);
		((IDynamicResourceHandler)border).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource9.Key);
		border.SetValue(Border.StrokeShapeProperty, new RoundRectangle
		{
			CornerRadius = new CornerRadius(8.0, 8.0, 8.0, 8.0)
		});
		border.SetValue(View.MarginProperty, new Thickness(0.0, 20.0, 0.0, 0.0));
		grid2.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto)));
		grid2.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Star)));
		grid2.SetValue(Microsoft.Maui.Controls.Layout.PaddingProperty, new Thickness(10.0));
		dynamicResourceExtension10.Key = "LBTE";
		XamlServiceProvider xamlServiceProvider10 = new XamlServiceProvider();
		xamlServiceProvider10.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(63, 29)));
		DynamicResource dynamicResource10 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension10).ProvideValue((IServiceProvider)xamlServiceProvider10);
		((IDynamicResourceHandler)label4).SetDynamicResource(Label.TextProperty, dynamicResource10.Key);
		dynamicResourceExtension11.Key = "Default40";
		XamlServiceProvider xamlServiceProvider11 = new XamlServiceProvider();
		xamlServiceProvider11.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(64, 29)));
		DynamicResource dynamicResource11 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension11).ProvideValue((IServiceProvider)xamlServiceProvider11);
		((IDynamicResourceHandler)label4).SetDynamicResource(Label.TextColorProperty, dynamicResource11.Key);
		label4.SetValue(Label.FontSizeProperty, 12.0);
		label4.SetValue(Label.FontAttributesProperty, FontAttributes.None);
		label4.SetValue(Element.AutomationIdProperty, "LblEmail-ConfirmData");
		grid2.Children.Add(label4);
		label5.SetValue(Grid.RowProperty, 1);
		bindingExtension.Path = "EmailMasked";
		bindingExtension.TypedBinding = new TypedBinding<ConfirmUserDataViewModel, string>((ConfirmUserDataViewModel P_0) => (P_0 != null) ? (P_0.EmailMasked, true) : default((string, bool)), (ConfirmUserDataViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.EmailMasked = P_1;
			}
		}, new Tuple<Func<ConfirmUserDataViewModel, object>, string>[1]
		{
			new Tuple<Func<ConfirmUserDataViewModel, object>, string>((ConfirmUserDataViewModel P_0) => P_0, "EmailMasked")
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
		label5.SetBinding(Label.TextProperty, typedBinding);
		dynamicResourceExtension12.Key = "Default80";
		XamlServiceProvider xamlServiceProvider12 = new XamlServiceProvider();
		xamlServiceProvider12.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(72, 29)));
		DynamicResource dynamicResource12 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension12).ProvideValue((IServiceProvider)xamlServiceProvider12);
		((IDynamicResourceHandler)label5).SetDynamicResource(Label.TextColorProperty, dynamicResource12.Key);
		label5.SetValue(Label.FontSizeProperty, 16.0);
		label5.SetValue(Element.AutomationIdProperty, "LblEmailValue-ConfirmData");
		grid2.Children.Add(label5);
		border.SetValue(Border.ContentProperty, grid2);
		verticalStackLayout.Children.Add(border);
		dynamicResourceExtension13.Key = "Primary10";
		XamlServiceProvider xamlServiceProvider13 = new XamlServiceProvider();
		xamlServiceProvider13.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(79, 21)));
		DynamicResource dynamicResource13 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension13).ProvideValue((IServiceProvider)xamlServiceProvider13);
		((IDynamicResourceHandler)border2).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource13.Key);
		border2.SetValue(Border.StrokeShapeProperty, new RoundRectangle
		{
			CornerRadius = new CornerRadius(8.0, 8.0, 8.0, 8.0)
		});
		border2.SetValue(View.MarginProperty, new Thickness(0.0, 20.0, 0.0, 0.0));
		grid3.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto)));
		grid3.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Star), new ColumnDefinition(GridLength.Auto)));
		grid3.SetValue(Microsoft.Maui.Controls.Layout.PaddingProperty, new Thickness(10.0));
		dynamicResourceExtension14.Key = "LBTCP";
		XamlServiceProvider xamlServiceProvider14 = new XamlServiceProvider();
		xamlServiceProvider14.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(88, 29)));
		DynamicResource dynamicResource14 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension14).ProvideValue((IServiceProvider)xamlServiceProvider14);
		((IDynamicResourceHandler)label6).SetDynamicResource(Label.TextProperty, dynamicResource14.Key);
		dynamicResourceExtension15.Key = "Default40";
		XamlServiceProvider xamlServiceProvider15 = new XamlServiceProvider();
		xamlServiceProvider15.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(89, 29)));
		DynamicResource dynamicResource15 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension15).ProvideValue((IServiceProvider)xamlServiceProvider15);
		((IDynamicResourceHandler)label6).SetDynamicResource(Label.TextColorProperty, dynamicResource15.Key);
		label6.SetValue(Label.FontSizeProperty, 12.0);
		label6.SetValue(Label.FontAttributesProperty, FontAttributes.None);
		label6.SetValue(Element.AutomationIdProperty, "LblPhone-ConfirmData");
		grid3.Children.Add(label6);
		label7.SetValue(Grid.RowProperty, 1);
		bindingExtension2.Path = "PhoneMasked";
		bindingExtension2.TypedBinding = new TypedBinding<ConfirmUserDataViewModel, string>((ConfirmUserDataViewModel P_0) => (P_0 != null) ? (P_0.PhoneMasked, true) : default((string, bool)), (ConfirmUserDataViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.PhoneMasked = P_1;
			}
		}, new Tuple<Func<ConfirmUserDataViewModel, object>, string>[1]
		{
			new Tuple<Func<ConfirmUserDataViewModel, object>, string>((ConfirmUserDataViewModel P_0) => P_0, "PhoneMasked")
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
		label7.SetBinding(Label.TextProperty, typedBinding2);
		dynamicResourceExtension16.Key = "Default80";
		XamlServiceProvider xamlServiceProvider16 = new XamlServiceProvider();
		xamlServiceProvider16.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(97, 29)));
		DynamicResource dynamicResource16 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension16).ProvideValue((IServiceProvider)xamlServiceProvider16);
		((IDynamicResourceHandler)label7).SetDynamicResource(Label.TextColorProperty, dynamicResource16.Key);
		label7.SetValue(Label.FontSizeProperty, 16.0);
		label7.SetValue(Element.AutomationIdProperty, "LblPhoneValue-ConfirmData");
		grid3.Children.Add(label7);
		border2.SetValue(Border.ContentProperty, grid3);
		verticalStackLayout.Children.Add(border2);
		dynamicResourceExtension17.Key = "Primary20";
		XamlServiceProvider xamlServiceProvider17 = new XamlServiceProvider();
		xamlServiceProvider17.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(104, 21)));
		DynamicResource dynamicResource17 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension17).ProvideValue((IServiceProvider)xamlServiceProvider17);
		((IDynamicResourceHandler)border3).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource17.Key);
		border3.SetValue(Border.StrokeShapeProperty, new RoundRectangle
		{
			CornerRadius = new CornerRadius(8.0, 8.0, 8.0, 8.0)
		});
		border3.SetValue(View.MarginProperty, new Thickness(0.0, 20.0, 0.0, 0.0));
		grid4.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Auto), new ColumnDefinition(GridLength.Star)));
		grid4.SetValue(Grid.ColumnSpacingProperty, 10.0);
		grid4.SetValue(Microsoft.Maui.Controls.Layout.PaddingProperty, new Thickness(10.0));
		label8.SetValue(Grid.ColumnProperty, 0);
		label8.SetValue(Label.TextProperty, value2);
		dynamicResourceExtension18.Key = "Primary50";
		XamlServiceProvider xamlServiceProvider18 = new XamlServiceProvider();
		xamlServiceProvider18.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(114, 29)));
		DynamicResource dynamicResource18 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension18).ProvideValue((IServiceProvider)xamlServiceProvider18);
		((IDynamicResourceHandler)label8).SetDynamicResource(Label.TextColorProperty, dynamicResource18.Key);
		label8.SetValue(Label.FontFamilyProperty, "FASolid");
		label8.SetValue(Label.FontSizeProperty, 20.0);
		label8.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		label8.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		grid4.Children.Add(label8);
		label9.SetValue(Grid.ColumnProperty, 1);
		dynamicResourceExtension19.Key = "LBL_DT_WARNING_UPD";
		XamlServiceProvider xamlServiceProvider19 = new XamlServiceProvider();
		xamlServiceProvider19.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(121, 29)));
		DynamicResource dynamicResource19 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension19).ProvideValue((IServiceProvider)xamlServiceProvider19);
		((IDynamicResourceHandler)label9).SetDynamicResource(Label.TextProperty, dynamicResource19.Key);
		dynamicResourceExtension20.Key = "Default80";
		XamlServiceProvider xamlServiceProvider20 = new XamlServiceProvider();
		xamlServiceProvider20.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(122, 29)));
		DynamicResource dynamicResource20 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension20).ProvideValue((IServiceProvider)xamlServiceProvider20);
		((IDynamicResourceHandler)label9).SetDynamicResource(Label.TextColorProperty, dynamicResource20.Key);
		label9.SetValue(Label.FontSizeProperty, 14.0);
		label9.SetValue(Label.LineBreakModeProperty, LineBreakMode.WordWrap);
		label9.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Start);
		grid4.Children.Add(label9);
		border3.SetValue(Border.ContentProperty, grid4);
		verticalStackLayout.Children.Add(border3);
		grid5.SetValue(Grid.RowProperty, 1);
		grid5.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Auto), new ColumnDefinition(GridLength.Star)));
		grid5.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		grid5.SetValue(View.MarginProperty, new Thickness(0.0));
		bindingExtension3.Mode = BindingMode.TwoWay;
		bindingExtension3.Path = "ConfirmDataChecked";
		bindingExtension3.TypedBinding = new TypedBinding<ConfirmUserDataViewModel, bool>((ConfirmUserDataViewModel P_0) => (P_0 != null) ? (P_0.ConfirmDataChecked, true) : default((bool, bool)), (ConfirmUserDataViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.ConfirmDataChecked = P_1;
			}
		}, new Tuple<Func<ConfirmUserDataViewModel, object>, string>[1]
		{
			new Tuple<Func<ConfirmUserDataViewModel, object>, string>((ConfirmUserDataViewModel P_0) => P_0, "ConfirmDataChecked")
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
		checkBox.SetBinding(CheckBox.IsCheckedProperty, typedBinding3);
		checkBox.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		checkBox.SetValue(VisualElement.ScaleProperty, 1.3);
		dynamicResourceExtension21.Key = "Primary50";
		XamlServiceProvider xamlServiceProvider21 = new XamlServiceProvider();
		xamlServiceProvider21.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(138, 25)));
		DynamicResource dynamicResource21 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension21).ProvideValue((IServiceProvider)xamlServiceProvider21);
		((IDynamicResourceHandler)checkBox).SetDynamicResource(CheckBox.ColorProperty, dynamicResource21.Key);
		checkBox.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		checkBox.SetValue(View.MarginProperty, new Thickness(0.0, 10.0, 10.0, 10.0));
		grid5.Children.Add(checkBox);
		label10.SetValue(Grid.ColumnProperty, 1);
		dynamicResourceExtension22.Key = "LBL_CK_DATA";
		XamlServiceProvider xamlServiceProvider22 = new XamlServiceProvider();
		xamlServiceProvider22.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(151, 25)));
		DynamicResource dynamicResource22 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension22).ProvideValue((IServiceProvider)xamlServiceProvider22);
		((IDynamicResourceHandler)label10).SetDynamicResource(Label.TextProperty, dynamicResource22.Key);
		dynamicResourceExtension23.Key = "Default80";
		XamlServiceProvider xamlServiceProvider23 = new XamlServiceProvider();
		xamlServiceProvider23.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(152, 25)));
		DynamicResource dynamicResource23 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension23).ProvideValue((IServiceProvider)xamlServiceProvider23);
		((IDynamicResourceHandler)label10).SetDynamicResource(Label.TextColorProperty, dynamicResource23.Key);
		label10.SetValue(Label.FontSizeProperty, 14.0);
		label10.SetValue(Label.LineBreakModeProperty, LineBreakMode.WordWrap);
		label10.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Center);
		label10.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
		label10.SetValue(Label.FontAutoScalingEnabledProperty, false);
		label10.SetValue(View.MarginProperty, new Thickness(0.0));
		grid5.Children.Add(label10);
		verticalStackLayout.Children.Add(grid5);
		grid6.Children.Add(verticalStackLayout);
		verticalStackLayout2.SetValue(Grid.RowProperty, 1);
		verticalStackLayout2.SetValue(View.MarginProperty, new Thickness(0.0, 20.0));
		dynamicResourceExtension24.Key = "BTN_CONFIRM";
		XamlServiceProvider xamlServiceProvider24 = new XamlServiceProvider();
		xamlServiceProvider24.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(168, 21)));
		DynamicResource dynamicResource24 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension24).ProvideValue((IServiceProvider)xamlServiceProvider24);
		((IDynamicResourceHandler)button).SetDynamicResource(Button.TextProperty, dynamicResource24.Key);
		bindingExtension4.Path = "ConfirmCommand";
		bindingExtension4.TypedBinding = new TypedBinding<ConfirmUserDataViewModel, IAsyncRelayCommand>((ConfirmUserDataViewModel P_0) => (P_0 != null) ? (P_0.ConfirmCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<ConfirmUserDataViewModel, object>, string>[1]
		{
			new Tuple<Func<ConfirmUserDataViewModel, object>, string>((ConfirmUserDataViewModel P_0) => P_0, "ConfirmCommand")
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
		button.SetBinding(Button.CommandProperty, typedBinding4);
		bindingExtension5.Path = "ConfirmIsEnabled";
		bindingExtension5.TypedBinding = new TypedBinding<ConfirmUserDataViewModel, bool>((ConfirmUserDataViewModel P_0) => (P_0 != null) ? (P_0.ConfirmIsEnabled, true) : default((bool, bool)), (ConfirmUserDataViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.ConfirmIsEnabled = P_1;
			}
		}, new Tuple<Func<ConfirmUserDataViewModel, object>, string>[1]
		{
			new Tuple<Func<ConfirmUserDataViewModel, object>, string>((ConfirmUserDataViewModel P_0) => P_0, "ConfirmIsEnabled")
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
		button.SetBinding(VisualElement.IsEnabledProperty, typedBinding5);
		dynamicResourceExtension25.Key = "PrimaryButtonStyle";
		XamlServiceProvider xamlServiceProvider25 = new XamlServiceProvider();
		xamlServiceProvider25.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(171, 21)));
		DynamicResource dynamicResource25 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension25).ProvideValue((IServiceProvider)xamlServiceProvider25);
		((IDynamicResourceHandler)button).SetDynamicResource(VisualElement.StyleProperty, dynamicResource25.Key);
		button.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		button.SetValue(Element.AutomationIdProperty, "BtnConfirm-CD");
		verticalStackLayout2.Children.Add(button);
		dynamicResourceExtension26.Key = "BTN_UPDATE";
		XamlServiceProvider xamlServiceProvider26 = new XamlServiceProvider();
		xamlServiceProvider26.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(176, 21)));
		DynamicResource dynamicResource26 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension26).ProvideValue((IServiceProvider)xamlServiceProvider26);
		((IDynamicResourceHandler)button2).SetDynamicResource(Button.TextProperty, dynamicResource26.Key);
		bindingExtension6.Path = "UpdateCommand";
		bindingExtension6.TypedBinding = new TypedBinding<ConfirmUserDataViewModel, IAsyncRelayCommand>((ConfirmUserDataViewModel P_0) => (P_0 != null) ? (P_0.UpdateCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<ConfirmUserDataViewModel, object>, string>[1]
		{
			new Tuple<Func<ConfirmUserDataViewModel, object>, string>((ConfirmUserDataViewModel P_0) => P_0, "UpdateCommand")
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
		button2.SetBinding(Button.CommandProperty, typedBinding6);
		dynamicResourceExtension27.Key = "PrimaryOutlineButtonStyle";
		XamlServiceProvider xamlServiceProvider27 = new XamlServiceProvider();
		xamlServiceProvider27.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(178, 21)));
		DynamicResource dynamicResource27 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension27).ProvideValue((IServiceProvider)xamlServiceProvider27);
		((IDynamicResourceHandler)button2).SetDynamicResource(VisualElement.StyleProperty, dynamicResource27.Key);
		button2.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		button2.SetValue(Element.AutomationIdProperty, "BtnCancel-CD");
		verticalStackLayout2.Children.Add(button2);
		grid6.Children.Add(verticalStackLayout2);
		grid7.Children.Add(grid6);
		confirmUserDataPage.SetValue(ContentPage.ContentProperty, grid7);
	}
}
