using System;
using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Collections.ObjectModel;
using System.Reflection;
using Colibri.App.Controls;
using Colibri.App.Controls.Converters;
using Colibri.App.Models.Controls;
using Colibri.App.ViewModels.Home.Home;
using CommunityToolkit.Mvvm.Input;
using Microsoft.Maui;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Controls.Internals;
using Microsoft.Maui.Controls.Shapes;
using Microsoft.Maui.Controls.Xaml;
using Microsoft.Maui.Controls.Xaml.Internals;

namespace Colibri.App.Features.Home.Home;

[XamlFilePath("Features/Home/Home/ControlsPage.xaml")]
public class ControlsPage : BasePage
{
	public ControlsPage(ControlsViewModel vm)
	{
		InitializeComponent();
		HideTabBar();
		BindingContext = vm;
	}

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private void InitializeComponent()
	{
		DynamicResourceExtension dynamicResourceExtension = new DynamicResourceExtension();
		StringToFontAwesomeIconConverter value = new StringToFontAwesomeIconConverter();
		CustomNavBar customNavBar = new CustomNavBar();
		DynamicResourceExtension dynamicResourceExtension2 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension3 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension4 = new DynamicResourceExtension();
		Label label = new Label();
		DynamicResourceExtension dynamicResourceExtension5 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension6 = new DynamicResourceExtension();
		Label label2 = new Label();
		DynamicResourceExtension dynamicResourceExtension7 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension8 = new DynamicResourceExtension();
		Label label3 = new Label();
		DynamicResourceExtension dynamicResourceExtension9 = new DynamicResourceExtension();
		BindingExtension bindingExtension = new BindingExtension();
		BindingExtension bindingExtension2 = new BindingExtension();
		BindingExtension bindingExtension3 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension10 = new DynamicResourceExtension();
		Picker picker = new Picker();
		VerticalStackLayout verticalStackLayout = new VerticalStackLayout();
		DynamicResourceExtension dynamicResourceExtension11 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension12 = new DynamicResourceExtension();
		Label label4 = new Label();
		DynamicResourceExtension dynamicResourceExtension13 = new DynamicResourceExtension();
		BindingExtension bindingExtension4 = new BindingExtension();
		BindingExtension bindingExtension5 = new BindingExtension();
		BindingExtension bindingExtension6 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension14 = new DynamicResourceExtension();
		Picker picker2 = new Picker();
		VerticalStackLayout verticalStackLayout2 = new VerticalStackLayout();
		DynamicResourceExtension dynamicResourceExtension15 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension16 = new DynamicResourceExtension();
		Label label5 = new Label();
		DynamicResourceExtension dynamicResourceExtension17 = new DynamicResourceExtension();
		BindingExtension bindingExtension7 = new BindingExtension();
		BindingExtension bindingExtension8 = new BindingExtension();
		BindingExtension bindingExtension9 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension18 = new DynamicResourceExtension();
		Picker picker3 = new Picker();
		VerticalStackLayout verticalStackLayout3 = new VerticalStackLayout();
		DynamicResourceExtension dynamicResourceExtension19 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension20 = new DynamicResourceExtension();
		Label label6 = new Label();
		BindingExtension bindingExtension10 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension21 = new DynamicResourceExtension();
		DataTemplate dataTemplate = new DataTemplate();
		ListView listView = new ListView();
		DynamicResourceExtension dynamicResourceExtension22 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension23 = new DynamicResourceExtension();
		BindingExtension bindingExtension11 = new BindingExtension();
		Button button = new Button();
		StackLayout stackLayout = new StackLayout();
		Grid grid = new Grid();
		Border border = new Border();
		ScrollView scrollView = new ScrollView();
		Grid grid2 = new Grid();
		ControlsPage controlsPage;
		NameScope nameScope = (NameScope)(NameScope.GetNameScope(controlsPage = this) ?? new NameScope());
		NameScope.SetNameScope(controlsPage, nameScope);
		grid2.transientNamescope = nameScope;
		customNavBar.transientNamescope = nameScope;
		scrollView.transientNamescope = nameScope;
		border.transientNamescope = nameScope;
		grid.transientNamescope = nameScope;
		label.transientNamescope = nameScope;
		label2.transientNamescope = nameScope;
		verticalStackLayout.transientNamescope = nameScope;
		label3.transientNamescope = nameScope;
		picker.transientNamescope = nameScope;
		verticalStackLayout2.transientNamescope = nameScope;
		label4.transientNamescope = nameScope;
		picker2.transientNamescope = nameScope;
		verticalStackLayout3.transientNamescope = nameScope;
		label5.transientNamescope = nameScope;
		picker3.transientNamescope = nameScope;
		label6.transientNamescope = nameScope;
		listView.transientNamescope = nameScope;
		stackLayout.transientNamescope = nameScope;
		button.transientNamescope = nameScope;
		dynamicResourceExtension.Key = "Background";
		XamlServiceProvider xamlServiceProvider = new XamlServiceProvider();
		xamlServiceProvider.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(12, 5)));
		DynamicResource dynamicResource = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension).ProvideValue((IServiceProvider)xamlServiceProvider);
		((IDynamicResourceHandler)controlsPage).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource.Key);
		controlsPage.Resources.Add("stringToFontAwesomeIconConverter", value);
		grid2.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star)));
		customNavBar.SetValue(Grid.RowProperty, 0);
		grid2.Children.Add(customNavBar);
		scrollView.SetValue(Grid.RowProperty, 1);
		scrollView.SetValue(ScrollView.PaddingProperty, new Thickness(0.0, 0.0, 0.0, 18.0));
		dynamicResourceExtension2.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider2 = new XamlServiceProvider();
		xamlServiceProvider2.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(22, 17)));
		DynamicResource dynamicResource2 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension2).ProvideValue((IServiceProvider)xamlServiceProvider2);
		((IDynamicResourceHandler)border).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource2.Key);
		border.SetValue(View.MarginProperty, new Thickness(18.0));
		border.SetValue(Border.PaddingProperty, new Thickness(15.0));
		border.SetValue(Border.StrokeShapeProperty, new RoundRectangle
		{
			CornerRadius = new CornerRadius(8.0, 8.0, 8.0, 8.0)
		});
		grid.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star), new RowDefinition(GridLength.Auto)));
		label.SetValue(Grid.RowProperty, 0);
		dynamicResourceExtension3.Key = "LBL_TM_CTRLS";
		XamlServiceProvider xamlServiceProvider3 = new XamlServiceProvider();
		xamlServiceProvider3.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(31, 25)));
		DynamicResource dynamicResource3 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension3).ProvideValue((IServiceProvider)xamlServiceProvider3);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextProperty, dynamicResource3.Key);
		dynamicResourceExtension4.Key = "Default80";
		XamlServiceProvider xamlServiceProvider4 = new XamlServiceProvider();
		xamlServiceProvider4.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(32, 25)));
		DynamicResource dynamicResource4 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension4).ProvideValue((IServiceProvider)xamlServiceProvider4);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextColorProperty, dynamicResource4.Key);
		label.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label.SetValue(Label.FontSizeProperty, 20.0);
		label.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		label.SetValue(Element.AutomationIdProperty, "LblTitle-Controls");
		grid.Children.Add(label);
		label2.SetValue(Grid.RowProperty, 1);
		dynamicResourceExtension5.Key = "LBL_ST_CAS";
		XamlServiceProvider xamlServiceProvider5 = new XamlServiceProvider();
		xamlServiceProvider5.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(40, 25)));
		DynamicResource dynamicResource5 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension5).ProvideValue((IServiceProvider)xamlServiceProvider5);
		((IDynamicResourceHandler)label2).SetDynamicResource(Label.TextProperty, dynamicResource5.Key);
		dynamicResourceExtension6.Key = "Default60";
		XamlServiceProvider xamlServiceProvider6 = new XamlServiceProvider();
		xamlServiceProvider6.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(41, 25)));
		DynamicResource dynamicResource6 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension6).ProvideValue((IServiceProvider)xamlServiceProvider6);
		((IDynamicResourceHandler)label2).SetDynamicResource(Label.TextColorProperty, dynamicResource6.Key);
		label2.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label2.SetValue(Label.FontSizeProperty, 16.0);
		label2.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		label2.SetValue(Label.LineBreakModeProperty, LineBreakMode.TailTruncation);
		label2.SetValue(Element.AutomationIdProperty, "LblDescription-Controls");
		grid.Children.Add(label2);
		verticalStackLayout.SetValue(Grid.RowProperty, 2);
		verticalStackLayout.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		dynamicResourceExtension7.Key = "LBL_OP_USEITIN";
		XamlServiceProvider xamlServiceProvider7 = new XamlServiceProvider();
		xamlServiceProvider7.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(52, 29)));
		DynamicResource dynamicResource7 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension7).ProvideValue((IServiceProvider)xamlServiceProvider7);
		((IDynamicResourceHandler)label3).SetDynamicResource(Label.TextProperty, dynamicResource7.Key);
		dynamicResourceExtension8.Key = "Default60";
		XamlServiceProvider xamlServiceProvider8 = new XamlServiceProvider();
		xamlServiceProvider8.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(53, 29)));
		DynamicResource dynamicResource8 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension8).ProvideValue((IServiceProvider)xamlServiceProvider8);
		((IDynamicResourceHandler)label3).SetDynamicResource(Label.TextColorProperty, dynamicResource8.Key);
		label3.SetValue(Label.FontSizeProperty, 14.0);
		label3.SetValue(Label.LineBreakModeProperty, LineBreakMode.TailTruncation);
		label3.SetValue(Element.AutomationIdProperty, "LblUseItIn-Controls");
		verticalStackLayout.Children.Add(label3);
		dynamicResourceExtension9.Key = "LBL_OP_USEITIN";
		XamlServiceProvider xamlServiceProvider9 = new XamlServiceProvider();
		xamlServiceProvider9.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(58, 29)));
		DynamicResource dynamicResource9 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension9).ProvideValue((IServiceProvider)xamlServiceProvider9);
		((IDynamicResourceHandler)picker).SetDynamicResource(Picker.TitleProperty, dynamicResource9.Key);
		bindingExtension.Path = "UseItInOptions";
		bindingExtension.TypedBinding = new TypedBinding<ControlsViewModel, List<PickerItem>>((ControlsViewModel P_0) => (P_0 != null) ? (P_0.UseItInOptions, true) : default((List<PickerItem>, bool)), (ControlsViewModel P_0, List<PickerItem> P_1) =>
		{
			if (P_0 != null)
			{
				P_0.UseItInOptions = P_1;
			}
		}, new Tuple<Func<ControlsViewModel, object>, string>[1]
		{
			new Tuple<Func<ControlsViewModel, object>, string>((ControlsViewModel P_0) => P_0, "UseItInOptions")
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
		picker.SetBinding(Picker.ItemsSourceProperty, typedBinding);
		bindingExtension2.Path = "Text";
		XamlServiceProvider xamlServiceProvider10 = new XamlServiceProvider();
		Type? typeFromHandle = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver = new XmlNamespaceResolver();
		xmlNamespaceResolver.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xmlNamespaceResolver.Add("local", "clr-namespace:Colibri.App.Features");
		xmlNamespaceResolver.Add("vm", "clr-namespace:Colibri.App.ViewModels.Home.Home");
		xmlNamespaceResolver.Add("vmm", "clr-namespace:Colibri.App.Models.Controls");
		xmlNamespaceResolver.Add("converters", "clr-namespace:Colibri.App.Controls.Converters");
		xmlNamespaceResolver.Add("controls", "clr-namespace:Colibri.App.Controls");
		xamlServiceProvider10.Add(typeFromHandle, new XamlTypeResolver(xmlNamespaceResolver, typeof(ControlsPage).Assembly));
		BindingBase itemDisplayBinding = ((IMarkupExtension<BindingBase>)bindingExtension2).ProvideValue((IServiceProvider)xamlServiceProvider10);
		picker.ItemDisplayBinding = itemDisplayBinding;
		bindingExtension3.Path = "UseItInSelectedOption";
		bindingExtension3.TypedBinding = new TypedBinding<ControlsViewModel, PickerItem>((ControlsViewModel P_0) => (P_0 != null) ? (P_0.UseItInSelectedOption, true) : default((PickerItem, bool)), (ControlsViewModel P_0, PickerItem P_1) =>
		{
			if (P_0 != null)
			{
				P_0.UseItInSelectedOption = P_1;
			}
		}, new Tuple<Func<ControlsViewModel, object>, string>[1]
		{
			new Tuple<Func<ControlsViewModel, object>, string>((ControlsViewModel P_0) => P_0, "UseItInSelectedOption")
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
		picker.SetBinding(Picker.SelectedItemProperty, typedBinding2);
		dynamicResourceExtension10.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider11 = new XamlServiceProvider();
		xamlServiceProvider11.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(62, 29)));
		DynamicResource dynamicResource10 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension10).ProvideValue((IServiceProvider)xamlServiceProvider11);
		((IDynamicResourceHandler)picker).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource10.Key);
		picker.SetValue(Element.AutomationIdProperty, "PkUseItIn-Controls");
		verticalStackLayout.Children.Add(picker);
		grid.Children.Add(verticalStackLayout);
		verticalStackLayout2.SetValue(Grid.RowProperty, 3);
		verticalStackLayout2.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		dynamicResourceExtension11.Key = "LBL_OP_SCHEDULES";
		XamlServiceProvider xamlServiceProvider12 = new XamlServiceProvider();
		xamlServiceProvider12.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(70, 29)));
		DynamicResource dynamicResource11 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension11).ProvideValue((IServiceProvider)xamlServiceProvider12);
		((IDynamicResourceHandler)label4).SetDynamicResource(Label.TextProperty, dynamicResource11.Key);
		dynamicResourceExtension12.Key = "Default60";
		XamlServiceProvider xamlServiceProvider13 = new XamlServiceProvider();
		xamlServiceProvider13.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(71, 29)));
		DynamicResource dynamicResource12 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension12).ProvideValue((IServiceProvider)xamlServiceProvider13);
		((IDynamicResourceHandler)label4).SetDynamicResource(Label.TextColorProperty, dynamicResource12.Key);
		label4.SetValue(Label.FontSizeProperty, 14.0);
		label4.SetValue(Label.LineBreakModeProperty, LineBreakMode.TailTruncation);
		label4.SetValue(Element.AutomationIdProperty, "LblSchedules-Controls");
		verticalStackLayout2.Children.Add(label4);
		dynamicResourceExtension13.Key = "LBL_OP_SCHEDULES";
		XamlServiceProvider xamlServiceProvider14 = new XamlServiceProvider();
		xamlServiceProvider14.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(76, 29)));
		DynamicResource dynamicResource13 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension13).ProvideValue((IServiceProvider)xamlServiceProvider14);
		((IDynamicResourceHandler)picker2).SetDynamicResource(Picker.TitleProperty, dynamicResource13.Key);
		bindingExtension4.Path = "SchedulesOptions";
		bindingExtension4.TypedBinding = new TypedBinding<ControlsViewModel, List<PickerItem>>((ControlsViewModel P_0) => (P_0 != null) ? (P_0.SchedulesOptions, true) : default((List<PickerItem>, bool)), (ControlsViewModel P_0, List<PickerItem> P_1) =>
		{
			if (P_0 != null)
			{
				P_0.SchedulesOptions = P_1;
			}
		}, new Tuple<Func<ControlsViewModel, object>, string>[1]
		{
			new Tuple<Func<ControlsViewModel, object>, string>((ControlsViewModel P_0) => P_0, "SchedulesOptions")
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
		picker2.SetBinding(Picker.ItemsSourceProperty, typedBinding3);
		bindingExtension5.Path = "Text";
		XamlServiceProvider xamlServiceProvider15 = new XamlServiceProvider();
		Type? typeFromHandle2 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver2 = new XmlNamespaceResolver();
		xmlNamespaceResolver2.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver2.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xmlNamespaceResolver2.Add("local", "clr-namespace:Colibri.App.Features");
		xmlNamespaceResolver2.Add("vm", "clr-namespace:Colibri.App.ViewModels.Home.Home");
		xmlNamespaceResolver2.Add("vmm", "clr-namespace:Colibri.App.Models.Controls");
		xmlNamespaceResolver2.Add("converters", "clr-namespace:Colibri.App.Controls.Converters");
		xmlNamespaceResolver2.Add("controls", "clr-namespace:Colibri.App.Controls");
		xamlServiceProvider15.Add(typeFromHandle2, new XamlTypeResolver(xmlNamespaceResolver2, typeof(ControlsPage).Assembly));
		BindingBase itemDisplayBinding2 = ((IMarkupExtension<BindingBase>)bindingExtension5).ProvideValue((IServiceProvider)xamlServiceProvider15);
		picker2.ItemDisplayBinding = itemDisplayBinding2;
		bindingExtension6.Path = "ScheduleSelectedOption";
		bindingExtension6.TypedBinding = new TypedBinding<ControlsViewModel, PickerItem>((ControlsViewModel P_0) => (P_0 != null) ? (P_0.ScheduleSelectedOption, true) : default((PickerItem, bool)), (ControlsViewModel P_0, PickerItem P_1) =>
		{
			if (P_0 != null)
			{
				P_0.ScheduleSelectedOption = P_1;
			}
		}, new Tuple<Func<ControlsViewModel, object>, string>[1]
		{
			new Tuple<Func<ControlsViewModel, object>, string>((ControlsViewModel P_0) => P_0, "ScheduleSelectedOption")
		});
		bindingExtension6.TypedBinding.Mode = bindingExtension6.Mode;
		bindingExtension6.TypedBinding.Converter = bindingExtension6.Converter;
		bindingExtension6.TypedBinding.ConverterParameter = bindingExtension6.ConverterParameter;
		bindingExtension6.TypedBinding.StringFormat = bindingExtension6.StringFormat;
		bindingExtension6.TypedBinding.Source = bindingExtension6.Source;
		bindingExtension6.TypedBinding.UpdateSourceEventName = bindingExtension6.UpdateSourceEventName;
		bindingExtension6.TypedBinding.FallbackValue = bindingExtension6.FallbackValue;
		bindingExtension6.TypedBinding.TargetNullValue = bindingExtension6.TargetNullValue;
		BindingBase typedBinding4 = bindingExtension6.TypedBinding;
		picker2.SetBinding(Picker.SelectedItemProperty, typedBinding4);
		dynamicResourceExtension14.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider16 = new XamlServiceProvider();
		xamlServiceProvider16.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(80, 29)));
		DynamicResource dynamicResource14 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension14).ProvideValue((IServiceProvider)xamlServiceProvider16);
		((IDynamicResourceHandler)picker2).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource14.Key);
		picker2.SetValue(Element.AutomationIdProperty, "PkSchedule-Controls");
		verticalStackLayout2.Children.Add(picker2);
		grid.Children.Add(verticalStackLayout2);
		verticalStackLayout3.SetValue(Grid.RowProperty, 4);
		verticalStackLayout3.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		dynamicResourceExtension15.Key = "LBL_OP_AMOUNT";
		XamlServiceProvider xamlServiceProvider17 = new XamlServiceProvider();
		xamlServiceProvider17.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(88, 29)));
		DynamicResource dynamicResource15 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension15).ProvideValue((IServiceProvider)xamlServiceProvider17);
		((IDynamicResourceHandler)label5).SetDynamicResource(Label.TextProperty, dynamicResource15.Key);
		dynamicResourceExtension16.Key = "Default60";
		XamlServiceProvider xamlServiceProvider18 = new XamlServiceProvider();
		xamlServiceProvider18.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(89, 29)));
		DynamicResource dynamicResource16 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension16).ProvideValue((IServiceProvider)xamlServiceProvider18);
		((IDynamicResourceHandler)label5).SetDynamicResource(Label.TextColorProperty, dynamicResource16.Key);
		label5.SetValue(Label.FontSizeProperty, 14.0);
		label5.SetValue(Label.LineBreakModeProperty, LineBreakMode.TailTruncation);
		label5.SetValue(Element.AutomationIdProperty, "LblAmount-Controls");
		verticalStackLayout3.Children.Add(label5);
		dynamicResourceExtension17.Key = "LBL_OP_AMOUNT";
		XamlServiceProvider xamlServiceProvider19 = new XamlServiceProvider();
		xamlServiceProvider19.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(94, 29)));
		DynamicResource dynamicResource17 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension17).ProvideValue((IServiceProvider)xamlServiceProvider19);
		((IDynamicResourceHandler)picker3).SetDynamicResource(Picker.TitleProperty, dynamicResource17.Key);
		bindingExtension7.Path = "AmountsOptions";
		bindingExtension7.TypedBinding = new TypedBinding<ControlsViewModel, List<PickerItem>>((ControlsViewModel P_0) => (P_0 != null) ? (P_0.AmountsOptions, true) : default((List<PickerItem>, bool)), (ControlsViewModel P_0, List<PickerItem> P_1) =>
		{
			if (P_0 != null)
			{
				P_0.AmountsOptions = P_1;
			}
		}, new Tuple<Func<ControlsViewModel, object>, string>[1]
		{
			new Tuple<Func<ControlsViewModel, object>, string>((ControlsViewModel P_0) => P_0, "AmountsOptions")
		});
		bindingExtension7.TypedBinding.Mode = bindingExtension7.Mode;
		bindingExtension7.TypedBinding.Converter = bindingExtension7.Converter;
		bindingExtension7.TypedBinding.ConverterParameter = bindingExtension7.ConverterParameter;
		bindingExtension7.TypedBinding.StringFormat = bindingExtension7.StringFormat;
		bindingExtension7.TypedBinding.Source = bindingExtension7.Source;
		bindingExtension7.TypedBinding.UpdateSourceEventName = bindingExtension7.UpdateSourceEventName;
		bindingExtension7.TypedBinding.FallbackValue = bindingExtension7.FallbackValue;
		bindingExtension7.TypedBinding.TargetNullValue = bindingExtension7.TargetNullValue;
		BindingBase typedBinding5 = bindingExtension7.TypedBinding;
		picker3.SetBinding(Picker.ItemsSourceProperty, typedBinding5);
		bindingExtension8.Path = "Text";
		XamlServiceProvider xamlServiceProvider20 = new XamlServiceProvider();
		Type? typeFromHandle3 = typeof(IXamlTypeResolver);
		XmlNamespaceResolver xmlNamespaceResolver3 = new XmlNamespaceResolver();
		xmlNamespaceResolver3.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
		xmlNamespaceResolver3.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
		xmlNamespaceResolver3.Add("local", "clr-namespace:Colibri.App.Features");
		xmlNamespaceResolver3.Add("vm", "clr-namespace:Colibri.App.ViewModels.Home.Home");
		xmlNamespaceResolver3.Add("vmm", "clr-namespace:Colibri.App.Models.Controls");
		xmlNamespaceResolver3.Add("converters", "clr-namespace:Colibri.App.Controls.Converters");
		xmlNamespaceResolver3.Add("controls", "clr-namespace:Colibri.App.Controls");
		xamlServiceProvider20.Add(typeFromHandle3, new XamlTypeResolver(xmlNamespaceResolver3, typeof(ControlsPage).Assembly));
		BindingBase itemDisplayBinding3 = ((IMarkupExtension<BindingBase>)bindingExtension8).ProvideValue((IServiceProvider)xamlServiceProvider20);
		picker3.ItemDisplayBinding = itemDisplayBinding3;
		bindingExtension9.Path = "AmountSelectedOption";
		bindingExtension9.TypedBinding = new TypedBinding<ControlsViewModel, PickerItem>((ControlsViewModel P_0) => (P_0 != null) ? (P_0.AmountSelectedOption, true) : default((PickerItem, bool)), (ControlsViewModel P_0, PickerItem P_1) =>
		{
			if (P_0 != null)
			{
				P_0.AmountSelectedOption = P_1;
			}
		}, new Tuple<Func<ControlsViewModel, object>, string>[1]
		{
			new Tuple<Func<ControlsViewModel, object>, string>((ControlsViewModel P_0) => P_0, "AmountSelectedOption")
		});
		bindingExtension9.TypedBinding.Mode = bindingExtension9.Mode;
		bindingExtension9.TypedBinding.Converter = bindingExtension9.Converter;
		bindingExtension9.TypedBinding.ConverterParameter = bindingExtension9.ConverterParameter;
		bindingExtension9.TypedBinding.StringFormat = bindingExtension9.StringFormat;
		bindingExtension9.TypedBinding.Source = bindingExtension9.Source;
		bindingExtension9.TypedBinding.UpdateSourceEventName = bindingExtension9.UpdateSourceEventName;
		bindingExtension9.TypedBinding.FallbackValue = bindingExtension9.FallbackValue;
		bindingExtension9.TypedBinding.TargetNullValue = bindingExtension9.TargetNullValue;
		BindingBase typedBinding6 = bindingExtension9.TypedBinding;
		picker3.SetBinding(Picker.SelectedItemProperty, typedBinding6);
		dynamicResourceExtension18.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider21 = new XamlServiceProvider();
		xamlServiceProvider21.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(98, 29)));
		DynamicResource dynamicResource18 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension18).ProvideValue((IServiceProvider)xamlServiceProvider21);
		((IDynamicResourceHandler)picker3).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource18.Key);
		picker3.SetValue(Element.AutomationIdProperty, "PkAmount-Controls");
		verticalStackLayout3.Children.Add(picker3);
		grid.Children.Add(verticalStackLayout3);
		label6.SetValue(Grid.RowProperty, 5);
		dynamicResourceExtension19.Key = "LBL_ST_SHOPS";
		XamlServiceProvider xamlServiceProvider22 = new XamlServiceProvider();
		xamlServiceProvider22.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(104, 25)));
		DynamicResource dynamicResource19 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension19).ProvideValue((IServiceProvider)xamlServiceProvider22);
		((IDynamicResourceHandler)label6).SetDynamicResource(Label.TextProperty, dynamicResource19.Key);
		dynamicResourceExtension20.Key = "Default60";
		XamlServiceProvider xamlServiceProvider23 = new XamlServiceProvider();
		xamlServiceProvider23.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(105, 25)));
		DynamicResource dynamicResource20 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension20).ProvideValue((IServiceProvider)xamlServiceProvider23);
		((IDynamicResourceHandler)label6).SetDynamicResource(Label.TextColorProperty, dynamicResource20.Key);
		label6.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label6.SetValue(Label.FontSizeProperty, 16.0);
		label6.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		label6.SetValue(Label.LineBreakModeProperty, LineBreakMode.TailTruncation);
		label6.SetValue(Element.AutomationIdProperty, "LblShops-Controls");
		grid.Children.Add(label6);
		listView.SetValue(Grid.RowProperty, 6);
		bindingExtension10.Path = "ShopsOptions";
		bindingExtension10.TypedBinding = new TypedBinding<ControlsViewModel, ObservableCollection<ActionItem>>((ControlsViewModel P_0) => (P_0 != null) ? (P_0.ShopsOptions, true) : default((ObservableCollection<ActionItem>, bool)), (ControlsViewModel P_0, ObservableCollection<ActionItem> P_1) =>
		{
			if (P_0 != null)
			{
				P_0.ShopsOptions = P_1;
			}
		}, new Tuple<Func<ControlsViewModel, object>, string>[1]
		{
			new Tuple<Func<ControlsViewModel, object>, string>((ControlsViewModel P_0) => P_0, "ShopsOptions")
		});
		bindingExtension10.TypedBinding.Mode = bindingExtension10.Mode;
		bindingExtension10.TypedBinding.Converter = bindingExtension10.Converter;
		bindingExtension10.TypedBinding.ConverterParameter = bindingExtension10.ConverterParameter;
		bindingExtension10.TypedBinding.StringFormat = bindingExtension10.StringFormat;
		bindingExtension10.TypedBinding.Source = bindingExtension10.Source;
		bindingExtension10.TypedBinding.UpdateSourceEventName = bindingExtension10.UpdateSourceEventName;
		bindingExtension10.TypedBinding.FallbackValue = bindingExtension10.FallbackValue;
		bindingExtension10.TypedBinding.TargetNullValue = bindingExtension10.TargetNullValue;
		BindingBase typedBinding7 = bindingExtension10.TypedBinding;
		listView.SetBinding(ItemsView<Cell>.ItemsSourceProperty, typedBinding7);
		listView.SetValue(ListView.SelectionModeProperty, ListViewSelectionMode.None);
		listView.SetValue(ListView.VerticalScrollBarVisibilityProperty, ScrollBarVisibility.Never);
		dynamicResourceExtension21.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider24 = new XamlServiceProvider();
		xamlServiceProvider24.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(116, 25)));
		DynamicResource dynamicResource21 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension21).ProvideValue((IServiceProvider)xamlServiceProvider24);
		((IDynamicResourceHandler)listView).SetDynamicResource(VisualElement.BackgroundProperty, dynamicResource21.Key);
		listView.SetValue(View.MarginProperty, new Thickness(0.0));
		listView.SetValue(ListView.SeparatorVisibilityProperty, SeparatorVisibility.None);
		listView.SetValue(ListView.HasUnevenRowsProperty, true);
		listView.SetValue(View.VerticalOptionsProperty, LayoutOptions.FillAndExpand);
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
		object[] array = new object[0 + 7];
		array[0] = dataTemplate;
		array[1] = listView;
		array[2] = grid;
		array[3] = border;
		array[4] = scrollView;
		array[5] = grid2;
		array[6] = controlsPage;
		object[] parentValues = array;
		ControlsPage root = controlsPage;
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
			NameScope nameScope98 = _scope96;
			NameScope nameScope99 = _scope97;
			NameScope nameScope100 = _scope98;
			NameScope nameScope101 = _scope99;
			NameScope nameScope102 = _scope100;
			NameScope nameScope103 = _scope101;
			NameScope nameScope104 = _scope102;
			NameScope nameScope105 = _scope103;
			NameScope nameScope106 = _scope104;
			NameScope nameScope107 = _scope105;
			NameScope nameScope108 = _scope106;
			NameScope nameScope109 = _scope107;
			NameScope nameScope110 = _scope108;
			NameScope nameScope111 = _scope109;
			NameScope nameScope112 = _scope110;
			NameScope nameScope113 = _scope111;
			NameScope nameScope114 = _scope112;
			NameScope nameScope115 = _scope113;
			NameScope nameScope116 = _scope114;
			NameScope nameScope117 = _scope115;
			NameScope nameScope118 = _scope116;
			NameScope nameScope119 = _scope117;
			NameScope nameScope120 = _scope118;
			NameScope nameScope121 = _scope119;
			NameScope nameScope122 = _scope120;
			NameScope nameScope123 = _scope121;
			NameScope nameScope124 = _scope122;
			NameScope nameScope125 = _scope123;
			NameScope nameScope126 = _scope124;
			NameScope nameScope127 = _scope125;
			NameScope nameScope128 = _scope126;
			NameScope nameScope129 = _scope127;
			NameScope nameScope130 = _scope128;
			NameScope nameScope131 = _scope129;
			NameScope nameScope132 = _scope130;
			NameScope nameScope133 = _scope131;
			NameScope nameScope134 = _scope132;
			NameScope nameScope135 = _scope133;
			NameScope nameScope136 = _scope134;
			NameScope nameScope137 = _scope135;
			NameScope nameScope138 = _scope136;
			NameScope nameScope139 = _scope137;
			NameScope nameScope140 = _scope138;
			NameScope nameScope141 = _scope139;
			NameScope nameScope142 = _scope140;
			NameScope nameScope143 = _scope141;
			NameScope nameScope144 = _scope142;
			NameScope nameScope145 = _scope143;
			NameScope nameScope146 = _scope144;
			NameScope nameScope147 = _scope145;
			NameScope nameScope148 = _scope146;
			NameScope nameScope149 = _scope147;
			NameScope nameScope150 = _scope148;
			BindingExtension bindingExtension12 = new BindingExtension();
			StaticResourceExtension staticResourceExtension = new StaticResourceExtension();
			BindingExtension bindingExtension13 = new BindingExtension();
			DynamicResourceExtension dynamicResourceExtension24 = new DynamicResourceExtension();
			FontImageSource fontImageSource = new FontImageSource();
			Image image = new Image();
			BindingExtension bindingExtension14 = new BindingExtension();
			DynamicResourceExtension dynamicResourceExtension25 = new DynamicResourceExtension();
			Label label7 = new Label();
			BindingExtension bindingExtension15 = new BindingExtension();
			DynamicResourceExtension dynamicResourceExtension26 = new DynamicResourceExtension();
			Switch obj = new Switch();
			DynamicResourceExtension dynamicResourceExtension27 = new DynamicResourceExtension();
			BoxView boxView = new BoxView();
			Grid grid3 = new Grid();
			ViewCell viewCell = new ViewCell();
			NameScope nameScope151 = new NameScope();
			NameScope.SetNameScope(viewCell, nameScope151);
			grid3.transientNamescope = nameScope151;
			image.transientNamescope = nameScope151;
			fontImageSource.transientNamescope = nameScope151;
			label7.transientNamescope = nameScope151;
			obj.transientNamescope = nameScope151;
			((INameScope)nameScope151).RegisterName("SwtEnableControl", (object)obj);
			if (obj.StyleId == null)
			{
				obj.StyleId = "SwtEnableControl";
			}
			boxView.transientNamescope = nameScope151;
			grid3.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto)));
			grid3.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Auto), new ColumnDefinition(GridLength.Star), new ColumnDefinition(GridLength.Auto)));
			grid3.SetValue(Grid.RowSpacingProperty, 10.0);
			grid3.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
			image.SetValue(Grid.RowProperty, 0);
			image.SetValue(Grid.ColumnProperty, 0);
			image.SetValue(VisualElement.HeightRequestProperty, 30.0);
			image.SetValue(VisualElement.WidthRequestProperty, 30.0);
			image.SetValue(View.MarginProperty, new Thickness(0.0));
			bindingExtension12.Path = "FontFamilyLeft";
			bindingExtension12.TypedBinding = new TypedBinding<ActionItem, string>((ActionItem P_0) => (P_0 != null) ? (P_0.FontFamilyLeft, true) : default((string, bool)), (ActionItem P_0, string P_1) =>
			{
				if (P_0 != null)
				{
					P_0.FontFamilyLeft = P_1;
				}
			}, new Tuple<Func<ActionItem, object>, string>[1]
			{
				new Tuple<Func<ActionItem, object>, string>((ActionItem P_0) => P_0, "FontFamilyLeft")
			});
			bindingExtension12.TypedBinding.Mode = bindingExtension12.Mode;
			bindingExtension12.TypedBinding.Converter = bindingExtension12.Converter;
			bindingExtension12.TypedBinding.ConverterParameter = bindingExtension12.ConverterParameter;
			bindingExtension12.TypedBinding.StringFormat = bindingExtension12.StringFormat;
			bindingExtension12.TypedBinding.Source = bindingExtension12.Source;
			bindingExtension12.TypedBinding.UpdateSourceEventName = bindingExtension12.UpdateSourceEventName;
			bindingExtension12.TypedBinding.FallbackValue = bindingExtension12.FallbackValue;
			bindingExtension12.TypedBinding.TargetNullValue = bindingExtension12.TargetNullValue;
			BindingBase typedBinding9 = bindingExtension12.TypedBinding;
			fontImageSource.SetBinding(FontImageSource.FontFamilyProperty, typedBinding9);
			staticResourceExtension.Key = "stringToFontAwesomeIconConverter";
			StaticResourceExtension staticResourceExtension2 = new StaticResourceExtension
			{
				Key = "stringToFontAwesomeIconConverter"
			};
			XamlServiceProvider xamlServiceProvider27 = new XamlServiceProvider();
			Type? typeFromHandle4 = typeof(IProvideValueTarget);
			int num;
			object[] array2 = new object[(num = parentValues.Length) + 5];
			Array.Copy(parentValues, 0, array2, 5, num);
			array2[0] = bindingExtension13;
			array2[1] = fontImageSource;
			array2[2] = image;
			array2[3] = grid3;
			array2[4] = viewCell;
			object service;
			xamlServiceProvider27.Add(typeFromHandle4, service = new SimpleValueTargetProvider(array2, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[13]
			{
				nameScope151, nameScope151, nameScope151, nameScope151, nameScope151, nameScope151, nameScope137, nameScope125, nameScope22, nameScope16,
				nameScope13, nameScope9, nameScope2
			}, root));
			xamlServiceProvider27.Add(typeof(IReferenceProvider), service);
			xamlServiceProvider27.Add(typeof(IRootObjectProvider), service);
			xamlServiceProvider27.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(139, 53)));
			object converter = staticResourceExtension2.ProvideValue(xamlServiceProvider27);
			bindingExtension13.Converter = (IValueConverter)converter;
			bindingExtension13.Path = "ImageLeft";
			bindingExtension13.TypedBinding = new TypedBinding<ActionItem, string>((ActionItem P_0) => (P_0 != null) ? (P_0.ImageLeft, true) : default((string, bool)), (ActionItem P_0, string P_1) =>
			{
				if (P_0 != null)
				{
					P_0.ImageLeft = P_1;
				}
			}, new Tuple<Func<ActionItem, object>, string>[1]
			{
				new Tuple<Func<ActionItem, object>, string>((ActionItem P_0) => P_0, "ImageLeft")
			});
			bindingExtension13.TypedBinding.Mode = bindingExtension13.Mode;
			bindingExtension13.TypedBinding.Converter = bindingExtension13.Converter;
			bindingExtension13.TypedBinding.ConverterParameter = bindingExtension13.ConverterParameter;
			bindingExtension13.TypedBinding.StringFormat = bindingExtension13.StringFormat;
			bindingExtension13.TypedBinding.Source = bindingExtension13.Source;
			bindingExtension13.TypedBinding.UpdateSourceEventName = bindingExtension13.UpdateSourceEventName;
			bindingExtension13.TypedBinding.FallbackValue = bindingExtension13.FallbackValue;
			bindingExtension13.TypedBinding.TargetNullValue = bindingExtension13.TargetNullValue;
			BindingBase typedBinding10 = bindingExtension13.TypedBinding;
			fontImageSource.SetBinding(FontImageSource.GlyphProperty, typedBinding10);
			dynamicResourceExtension24.Key = "TxtContrast";
			XamlServiceProvider xamlServiceProvider28 = new XamlServiceProvider();
			xamlServiceProvider28.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(140, 53)));
			DynamicResource dynamicResource24 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension24).ProvideValue((IServiceProvider)xamlServiceProvider28);
			((IDynamicResourceHandler)fontImageSource).SetDynamicResource(FontImageSource.ColorProperty, dynamicResource24.Key);
			fontImageSource.SetValue(FontImageSource.SizeProperty, 28.0);
			image.SetValue(Image.SourceProperty, fontImageSource);
			grid3.Children.Add(image);
			label7.SetValue(Grid.RowProperty, 0);
			label7.SetValue(Grid.ColumnProperty, 1);
			bindingExtension14.Path = "Text";
			bindingExtension14.TypedBinding = new TypedBinding<ActionItem, string>((ActionItem P_0) => (P_0 != null) ? (P_0.Text, true) : default((string, bool)), (ActionItem P_0, string P_1) =>
			{
				if (P_0 != null)
				{
					P_0.Text = P_1;
				}
			}, new Tuple<Func<ActionItem, object>, string>[1]
			{
				new Tuple<Func<ActionItem, object>, string>((ActionItem P_0) => P_0, "Text")
			});
			bindingExtension14.TypedBinding.Mode = bindingExtension14.Mode;
			bindingExtension14.TypedBinding.Converter = bindingExtension14.Converter;
			bindingExtension14.TypedBinding.ConverterParameter = bindingExtension14.ConverterParameter;
			bindingExtension14.TypedBinding.StringFormat = bindingExtension14.StringFormat;
			bindingExtension14.TypedBinding.Source = bindingExtension14.Source;
			bindingExtension14.TypedBinding.UpdateSourceEventName = bindingExtension14.UpdateSourceEventName;
			bindingExtension14.TypedBinding.FallbackValue = bindingExtension14.FallbackValue;
			bindingExtension14.TypedBinding.TargetNullValue = bindingExtension14.TargetNullValue;
			BindingBase typedBinding11 = bindingExtension14.TypedBinding;
			label7.SetBinding(Label.TextProperty, typedBinding11);
			label7.SetValue(Label.LineBreakModeProperty, LineBreakMode.TailTruncation);
			dynamicResourceExtension25.Key = "Default100";
			XamlServiceProvider xamlServiceProvider29 = new XamlServiceProvider();
			xamlServiceProvider29.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(150, 45)));
			DynamicResource dynamicResource25 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension25).ProvideValue((IServiceProvider)xamlServiceProvider29);
			((IDynamicResourceHandler)label7).SetDynamicResource(Label.TextColorProperty, dynamicResource25.Key);
			label7.SetValue(Label.FontSizeProperty, 16.0);
			label7.SetValue(View.MarginProperty, new Thickness(10.0, 0.0));
			label7.SetValue(Label.PaddingProperty, new Thickness(0.0));
			label7.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
			grid3.Children.Add(label7);
			obj.SetValue(Grid.RowProperty, 0);
			obj.SetValue(Grid.ColumnProperty, 1);
			bindingExtension15.Mode = BindingMode.TwoWay;
			bindingExtension15.Path = "IsEnabled";
			bindingExtension15.TypedBinding = new TypedBinding<ActionItem, bool>((ActionItem P_0) => (P_0 != null) ? (P_0.IsEnabled, true) : default((bool, bool)), (ActionItem P_0, bool P_1) =>
			{
				if (P_0 != null)
				{
					P_0.IsEnabled = P_1;
				}
			}, new Tuple<Func<ActionItem, object>, string>[1]
			{
				new Tuple<Func<ActionItem, object>, string>((ActionItem P_0) => P_0, "IsEnabled")
			});
			bindingExtension15.TypedBinding.Mode = bindingExtension15.Mode;
			bindingExtension15.TypedBinding.Converter = bindingExtension15.Converter;
			bindingExtension15.TypedBinding.ConverterParameter = bindingExtension15.ConverterParameter;
			bindingExtension15.TypedBinding.StringFormat = bindingExtension15.StringFormat;
			bindingExtension15.TypedBinding.Source = bindingExtension15.Source;
			bindingExtension15.TypedBinding.UpdateSourceEventName = bindingExtension15.UpdateSourceEventName;
			bindingExtension15.TypedBinding.FallbackValue = bindingExtension15.FallbackValue;
			bindingExtension15.TypedBinding.TargetNullValue = bindingExtension15.TargetNullValue;
			BindingBase typedBinding12 = bindingExtension15.TypedBinding;
			obj.SetBinding(Switch.IsToggledProperty, typedBinding12);
			obj.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
			obj.SetValue(View.HorizontalOptionsProperty, LayoutOptions.End);
			obj.SetValue(View.MarginProperty, new Thickness(0.0));
			dynamicResourceExtension26.Key = "SwitchPrimaryStyle";
			XamlServiceProvider xamlServiceProvider30 = new XamlServiceProvider();
			xamlServiceProvider30.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(164, 45)));
			DynamicResource dynamicResource26 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension26).ProvideValue((IServiceProvider)xamlServiceProvider30);
			((IDynamicResourceHandler)obj).SetDynamicResource(VisualElement.StyleProperty, dynamicResource26.Key);
			obj.SetValue(Element.AutomationIdProperty, "SwtOnCategory-Controls");
			grid3.Children.Add(obj);
			boxView.SetValue(Grid.RowProperty, 1);
			boxView.SetValue(Grid.ColumnSpanProperty, 3);
			boxView.SetValue(View.MarginProperty, new Thickness(0.0));
			dynamicResourceExtension27.Key = "LineStyle";
			XamlServiceProvider xamlServiceProvider31 = new XamlServiceProvider();
			xamlServiceProvider31.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(171, 45)));
			DynamicResource dynamicResource27 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension27).ProvideValue((IServiceProvider)xamlServiceProvider31);
			((IDynamicResourceHandler)boxView).SetDynamicResource(VisualElement.StyleProperty, dynamicResource27.Key);
			grid3.Children.Add(boxView);
			viewCell.View = grid3;
			return viewCell;
		};
		listView.SetValue(ItemsView<Cell>.ItemTemplateProperty, dataTemplate);
		grid.Children.Add(listView);
		stackLayout.SetValue(Grid.RowProperty, 7);
		stackLayout.SetValue(StackLayout.OrientationProperty, StackOrientation.Vertical);
		stackLayout.SetValue(View.MarginProperty, new Thickness(0.0, 40.0, 0.0, 0.0));
		dynamicResourceExtension22.Key = "PrimaryButtonStyle";
		XamlServiceProvider xamlServiceProvider25 = new XamlServiceProvider();
		xamlServiceProvider25.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(184, 29)));
		DynamicResource dynamicResource22 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension22).ProvideValue((IServiceProvider)xamlServiceProvider25);
		((IDynamicResourceHandler)button).SetDynamicResource(VisualElement.StyleProperty, dynamicResource22.Key);
		dynamicResourceExtension23.Key = "BNT_SAVE";
		XamlServiceProvider xamlServiceProvider26 = new XamlServiceProvider();
		xamlServiceProvider26.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(185, 29)));
		DynamicResource dynamicResource23 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension23).ProvideValue((IServiceProvider)xamlServiceProvider26);
		((IDynamicResourceHandler)button).SetDynamicResource(Button.TextProperty, dynamicResource23.Key);
		bindingExtension11.Path = "SaveCommand";
		bindingExtension11.TypedBinding = new TypedBinding<ControlsViewModel, IAsyncRelayCommand>((ControlsViewModel P_0) => (P_0 != null) ? (P_0.SaveCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<ControlsViewModel, object>, string>[1]
		{
			new Tuple<Func<ControlsViewModel, object>, string>((ControlsViewModel P_0) => P_0, "SaveCommand")
		});
		bindingExtension11.TypedBinding.Mode = bindingExtension11.Mode;
		bindingExtension11.TypedBinding.Converter = bindingExtension11.Converter;
		bindingExtension11.TypedBinding.ConverterParameter = bindingExtension11.ConverterParameter;
		bindingExtension11.TypedBinding.StringFormat = bindingExtension11.StringFormat;
		bindingExtension11.TypedBinding.Source = bindingExtension11.Source;
		bindingExtension11.TypedBinding.UpdateSourceEventName = bindingExtension11.UpdateSourceEventName;
		bindingExtension11.TypedBinding.FallbackValue = bindingExtension11.FallbackValue;
		bindingExtension11.TypedBinding.TargetNullValue = bindingExtension11.TargetNullValue;
		BindingBase typedBinding8 = bindingExtension11.TypedBinding;
		button.SetBinding(Button.CommandProperty, typedBinding8);
		button.SetValue(Element.AutomationIdProperty, "BtnSave-Controls");
		stackLayout.Children.Add(button);
		grid.Children.Add(stackLayout);
		border.SetValue(Border.ContentProperty, grid);
		scrollView.Content = border;
		grid2.Children.Add(scrollView);
		controlsPage.SetValue(ContentPage.ContentProperty, grid2);
	}
}
