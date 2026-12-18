using System;
using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Diagnostics.CodeAnalysis;
using System.Reflection;
using System.Windows.Input;
using Colibri.App.Controls;
using Colibri.App.Controls.Behaviors;
using Colibri.App.Controls.Converters;
using Colibri.App.Models.Controls;
using Colibri.App.Models.Transfer;
using Colibri.App.ViewModels.Home.Transfer;
using CommunityToolkit.Mvvm.Input;
using Microsoft.Maui;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Controls.Internals;
using Microsoft.Maui.Controls.Shapes;
using Microsoft.Maui.Controls.Xaml;
using Microsoft.Maui.Controls.Xaml.Internals;
using Microsoft.Maui.Converters;

namespace Colibri.App.Features.Home.Transfer;

[XamlFilePath("Features/Home/Transfer/DestinationAccount.xaml")]
public class DestinationAccount : BasePage
{
	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Switch SwtSaveAccount;

	public DestinationAccount(DestinationAccountViewModel vm)
	{
		InitializeComponent();
		HideTabBar();
		BindingContext = vm;
	}

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	[MemberNotNull("SwtSaveAccount")]
	private void InitializeComponent()
	{
		DynamicResourceExtension dynamicResourceExtension = new DynamicResourceExtension();
		StringToBxlIconConverter value = new StringToBxlIconConverter();
		StringToImageSourceConverter value2 = new StringToImageSourceConverter();
		CustomNavBar customNavBar = new CustomNavBar();
		DynamicResourceExtension dynamicResourceExtension2 = new DynamicResourceExtension();
		BindingExtension bindingExtension = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension3 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension4 = new DynamicResourceExtension();
		Label label = new Label();
		BindingExtension bindingExtension2 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension5 = new DynamicResourceExtension();
		BindingExtension bindingExtension3 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension6 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension7 = new DynamicResourceExtension();
		MaxLengthBehavior maxLengthBehavior = new MaxLengthBehavior();
		Entry entry = new Entry();
		BindingExtension bindingExtension4 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension8 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension9 = new DynamicResourceExtension();
		MaxLengthBehavior maxLengthBehavior2 = new MaxLengthBehavior();
		Entry entry2 = new Entry();
		DynamicResourceExtension dynamicResourceExtension10 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension11 = new DynamicResourceExtension();
		Label label2 = new Label();
		BindingExtension bindingExtension5 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension12 = new DynamicResourceExtension();
		Switch obj = new Switch();
		Grid grid = new Grid();
		DynamicResourceExtension dynamicResourceExtension13 = new DynamicResourceExtension();
		BindingExtension bindingExtension6 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension14 = new DynamicResourceExtension();
		Button button = new Button();
		VerticalStackLayout verticalStackLayout = new VerticalStackLayout();
		Border border = new Border();
		DynamicResourceExtension dynamicResourceExtension15 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension16 = new DynamicResourceExtension();
		Label label3 = new Label();
		DynamicResourceExtension dynamicResourceExtension17 = new DynamicResourceExtension();
		BindingExtension bindingExtension7 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension18 = new DynamicResourceExtension();
		DataTemplate dataTemplate = new DataTemplate();
		CollectionView collectionView = new CollectionView();
		ScrollView scrollView = new ScrollView();
		StackLayout stackLayout = new StackLayout();
		Border border2 = new Border();
		Grid grid2 = new Grid();
		ScrollView scrollView2 = new ScrollView();
		Grid grid3 = new Grid();
		DestinationAccount destinationAccount;
		NameScope nameScope = (NameScope)(NameScope.GetNameScope(destinationAccount = this) ?? new NameScope());
		NameScope.SetNameScope(destinationAccount, nameScope);
		grid3.transientNamescope = nameScope;
		customNavBar.transientNamescope = nameScope;
		scrollView2.transientNamescope = nameScope;
		grid2.transientNamescope = nameScope;
		label.transientNamescope = nameScope;
		border.transientNamescope = nameScope;
		verticalStackLayout.transientNamescope = nameScope;
		entry.transientNamescope = nameScope;
		entry2.transientNamescope = nameScope;
		grid.transientNamescope = nameScope;
		label2.transientNamescope = nameScope;
		obj.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("SwtSaveAccount", (object)obj);
		if (obj.StyleId == null)
		{
			obj.StyleId = "SwtSaveAccount";
		}
		button.transientNamescope = nameScope;
		label3.transientNamescope = nameScope;
		border2.transientNamescope = nameScope;
		stackLayout.transientNamescope = nameScope;
		scrollView.transientNamescope = nameScope;
		collectionView.transientNamescope = nameScope;
		SwtSaveAccount = obj;
		dynamicResourceExtension.Key = "Background";
		XamlServiceProvider xamlServiceProvider = new XamlServiceProvider();
		xamlServiceProvider.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(9, 17)));
		DynamicResource dynamicResource = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension).ProvideValue((IServiceProvider)xamlServiceProvider);
		((IDynamicResourceHandler)destinationAccount).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource.Key);
		destinationAccount.SetValue(Page.TitleProperty, "DestinationAccount");
		destinationAccount.Resources.Add("stringToBxlIconConverter", value);
		destinationAccount.Resources.Add("stringToImageSourceConverter", value2);
		grid3.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star)));
		customNavBar.SetValue(Grid.RowProperty, 0);
		grid3.Children.Add(customNavBar);
		scrollView2.SetValue(Grid.RowProperty, 1);
		scrollView2.SetValue(ScrollView.PaddingProperty, new Thickness(0.0, 0.0, 0.0, 18.0));
		grid2.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star)));
		dynamicResourceExtension2.Key = "Background";
		XamlServiceProvider xamlServiceProvider2 = new XamlServiceProvider();
		xamlServiceProvider2.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(25, 17)));
		DynamicResource dynamicResource2 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension2).ProvideValue((IServiceProvider)xamlServiceProvider2);
		((IDynamicResourceHandler)grid2).SetDynamicResource(VisualElement.BackgroundProperty, dynamicResource2.Key);
		label.SetValue(Grid.RowProperty, 0);
		bindingExtension.Path = "AllowAddAccount";
		bindingExtension.TypedBinding = new TypedBinding<DestinationAccountViewModel, bool>((DestinationAccountViewModel P_0) => (P_0 != null) ? (P_0.AllowAddAccount, true) : default((bool, bool)), (DestinationAccountViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.AllowAddAccount = P_1;
			}
		}, new Tuple<Func<DestinationAccountViewModel, object>, string>[1]
		{
			new Tuple<Func<DestinationAccountViewModel, object>, string>((DestinationAccountViewModel P_0) => P_0, "AllowAddAccount")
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
		label.SetBinding(VisualElement.IsVisibleProperty, typedBinding);
		dynamicResourceExtension3.Key = "LBTD";
		XamlServiceProvider xamlServiceProvider3 = new XamlServiceProvider();
		xamlServiceProvider3.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(30, 21)));
		DynamicResource dynamicResource3 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension3).ProvideValue((IServiceProvider)xamlServiceProvider3);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextProperty, dynamicResource3.Key);
		label.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Center);
		label.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		dynamicResourceExtension4.Key = "Default80";
		XamlServiceProvider xamlServiceProvider4 = new XamlServiceProvider();
		xamlServiceProvider4.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(33, 21)));
		DynamicResource dynamicResource4 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension4).ProvideValue((IServiceProvider)xamlServiceProvider4);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextColorProperty, dynamicResource4.Key);
		label.SetValue(Label.FontSizeProperty, 20.0);
		label.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label.SetValue(View.MarginProperty, new Thickness(18.0, 10.0));
		label.SetValue(Element.AutomationIdProperty, "LblTitle-DestinationAccount");
		grid2.Children.Add(label);
		border.SetValue(Grid.RowProperty, 1);
		bindingExtension2.Path = "AllowAddAccount";
		bindingExtension2.TypedBinding = new TypedBinding<DestinationAccountViewModel, bool>((DestinationAccountViewModel P_0) => (P_0 != null) ? (P_0.AllowAddAccount, true) : default((bool, bool)), (DestinationAccountViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.AllowAddAccount = P_1;
			}
		}, new Tuple<Func<DestinationAccountViewModel, object>, string>[1]
		{
			new Tuple<Func<DestinationAccountViewModel, object>, string>((DestinationAccountViewModel P_0) => P_0, "AllowAddAccount")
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
		border.SetBinding(VisualElement.IsVisibleProperty, typedBinding2);
		dynamicResourceExtension5.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider5 = new XamlServiceProvider();
		xamlServiceProvider5.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(42, 21)));
		DynamicResource dynamicResource5 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension5).ProvideValue((IServiceProvider)xamlServiceProvider5);
		((IDynamicResourceHandler)border).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource5.Key);
		border.SetValue(Border.StrokeShapeProperty, new RoundRectangle
		{
			CornerRadius = new CornerRadius(8.0, 8.0, 8.0, 8.0)
		});
		border.SetValue(View.MarginProperty, new Thickness(18.0, 10.0));
		border.SetValue(Border.PaddingProperty, new Thickness(20.0));
		bindingExtension3.Path = "Account";
		bindingExtension3.TypedBinding = new TypedBinding<DestinationAccountViewModel, string>((DestinationAccountViewModel P_0) => (P_0 != null) ? (P_0.Account, true) : default((string, bool)), (DestinationAccountViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.Account = P_1;
			}
		}, new Tuple<Func<DestinationAccountViewModel, object>, string>[1]
		{
			new Tuple<Func<DestinationAccountViewModel, object>, string>((DestinationAccountViewModel P_0) => P_0, "Account")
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
		entry.SetValue(Entry.KeyboardProperty, new KeyboardTypeConverter().ConvertFromInvariantString("Numeric"));
		dynamicResourceExtension6.Key = "PHTNA";
		XamlServiceProvider xamlServiceProvider6 = new XamlServiceProvider();
		xamlServiceProvider6.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(50, 32)));
		DynamicResource dynamicResource6 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension6).ProvideValue((IServiceProvider)xamlServiceProvider6);
		((IDynamicResourceHandler)entry).SetDynamicResource(Entry.PlaceholderProperty, dynamicResource6.Key);
		entry.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		entry.SetValue(View.MarginProperty, new Thickness(0.0, 0.0, 0.0, 20.0));
		dynamicResourceExtension7.Key = "EntryStyle";
		XamlServiceProvider xamlServiceProvider7 = new XamlServiceProvider();
		xamlServiceProvider7.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(53, 32)));
		DynamicResource dynamicResource7 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension7).ProvideValue((IServiceProvider)xamlServiceProvider7);
		((IDynamicResourceHandler)entry).SetDynamicResource(VisualElement.StyleProperty, dynamicResource7.Key);
		entry.SetValue(Element.AutomationIdProperty, "EntryAccount-DestinationAccount");
		maxLengthBehavior.SetValue(MaxLengthBehavior.MaxLengthProperty, 12);
		((ICollection<Behavior>)entry.GetValue(VisualElement.BehaviorsProperty)).Add((Behavior)maxLengthBehavior);
		verticalStackLayout.Children.Add(entry);
		bindingExtension4.Path = "NickName";
		bindingExtension4.TypedBinding = new TypedBinding<DestinationAccountViewModel, string>((DestinationAccountViewModel P_0) => (P_0 != null) ? (P_0.NickName, true) : default((string, bool)), (DestinationAccountViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.NickName = P_1;
			}
		}, new Tuple<Func<DestinationAccountViewModel, object>, string>[1]
		{
			new Tuple<Func<DestinationAccountViewModel, object>, string>((DestinationAccountViewModel P_0) => P_0, "NickName")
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
		entry2.SetBinding(Entry.TextProperty, typedBinding4);
		dynamicResourceExtension8.Key = "PHTA";
		XamlServiceProvider xamlServiceProvider8 = new XamlServiceProvider();
		xamlServiceProvider8.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(61, 32)));
		DynamicResource dynamicResource8 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension8).ProvideValue((IServiceProvider)xamlServiceProvider8);
		((IDynamicResourceHandler)entry2).SetDynamicResource(Entry.PlaceholderProperty, dynamicResource8.Key);
		entry2.SetValue(Entry.KeyboardProperty, new KeyboardTypeConverter().ConvertFromInvariantString("Text"));
		entry2.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		entry2.SetValue(View.MarginProperty, new Thickness(0.0, 0.0, 0.0, 20.0));
		dynamicResourceExtension9.Key = "EntryStyle";
		XamlServiceProvider xamlServiceProvider9 = new XamlServiceProvider();
		xamlServiceProvider9.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(65, 32)));
		DynamicResource dynamicResource9 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension9).ProvideValue((IServiceProvider)xamlServiceProvider9);
		((IDynamicResourceHandler)entry2).SetDynamicResource(VisualElement.StyleProperty, dynamicResource9.Key);
		entry2.SetValue(Element.AutomationIdProperty, "EntryAlias-DestinationAccount");
		maxLengthBehavior2.SetValue(MaxLengthBehavior.MaxLengthProperty, 20);
		((ICollection<Behavior>)entry2.GetValue(VisualElement.BehaviorsProperty)).Add((Behavior)maxLengthBehavior2);
		verticalStackLayout.Children.Add(entry2);
		grid.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Auto), new ColumnDefinition(GridLength.Star)));
		grid.SetValue(View.MarginProperty, new Thickness(0.0, 0.0, 0.0, 20.0));
		label2.SetValue(Grid.ColumnProperty, 0);
		dynamicResourceExtension10.Key = "LBTRD";
		XamlServiceProvider xamlServiceProvider10 = new XamlServiceProvider();
		xamlServiceProvider10.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(76, 33)));
		DynamicResource dynamicResource10 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension10).ProvideValue((IServiceProvider)xamlServiceProvider10);
		((IDynamicResourceHandler)label2).SetDynamicResource(Label.TextProperty, dynamicResource10.Key);
		dynamicResourceExtension11.Key = "Default80";
		XamlServiceProvider xamlServiceProvider11 = new XamlServiceProvider();
		xamlServiceProvider11.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(77, 33)));
		DynamicResource dynamicResource11 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension11).ProvideValue((IServiceProvider)xamlServiceProvider11);
		((IDynamicResourceHandler)label2).SetDynamicResource(Label.TextColorProperty, dynamicResource11.Key);
		label2.SetValue(Label.FontSizeProperty, 12.0);
		label2.SetValue(Label.LineBreakModeProperty, LineBreakMode.WordWrap);
		label2.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		label2.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		label2.SetValue(Element.AutomationIdProperty, "LblDescSaveCard-DestinationAccount");
		grid.Children.Add(label2);
		obj.SetValue(Grid.ColumnProperty, 1);
		bindingExtension5.Path = "SaveAccount";
		bindingExtension5.TypedBinding = new TypedBinding<DestinationAccountViewModel, bool>((DestinationAccountViewModel P_0) => (P_0 != null) ? (P_0.SaveAccount, true) : default((bool, bool)), (DestinationAccountViewModel P_0, bool P_1) =>
		{
			if (P_0 != null)
			{
				P_0.SaveAccount = P_1;
			}
		}, new Tuple<Func<DestinationAccountViewModel, object>, string>[1]
		{
			new Tuple<Func<DestinationAccountViewModel, object>, string>((DestinationAccountViewModel P_0) => P_0, "SaveAccount")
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
		obj.SetBinding(Switch.IsToggledProperty, typedBinding5);
		dynamicResourceExtension12.Key = "SwitchPrimaryStyle";
		XamlServiceProvider xamlServiceProvider12 = new XamlServiceProvider();
		xamlServiceProvider12.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(88, 33)));
		DynamicResource dynamicResource12 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension12).ProvideValue((IServiceProvider)xamlServiceProvider12);
		((IDynamicResourceHandler)obj).SetDynamicResource(VisualElement.StyleProperty, dynamicResource12.Key);
		obj.SetValue(View.HorizontalOptionsProperty, LayoutOptions.End);
		obj.SetValue(Element.AutomationIdProperty, "SwtSaveCard-DestinationAccount");
		grid.Children.Add(obj);
		verticalStackLayout.Children.Add(grid);
		button.SetValue(VisualElement.IsEnabledProperty, true);
		dynamicResourceExtension13.Key = "PrimaryButtonStyle";
		XamlServiceProvider xamlServiceProvider13 = new XamlServiceProvider();
		xamlServiceProvider13.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(94, 33)));
		DynamicResource dynamicResource13 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension13).ProvideValue((IServiceProvider)xamlServiceProvider13);
		((IDynamicResourceHandler)button).SetDynamicResource(VisualElement.StyleProperty, dynamicResource13.Key);
		bindingExtension6.Path = "ContinueCommand";
		bindingExtension6.TypedBinding = new TypedBinding<DestinationAccountViewModel, IAsyncRelayCommand>((DestinationAccountViewModel P_0) => (P_0 != null) ? (P_0.ContinueCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<DestinationAccountViewModel, object>, string>[1]
		{
			new Tuple<Func<DestinationAccountViewModel, object>, string>((DestinationAccountViewModel P_0) => P_0, "ContinueCommand")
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
		button.SetBinding(Button.CommandProperty, typedBinding6);
		dynamicResourceExtension14.Key = "BNTC";
		XamlServiceProvider xamlServiceProvider14 = new XamlServiceProvider();
		xamlServiceProvider14.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(96, 33)));
		DynamicResource dynamicResource14 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension14).ProvideValue((IServiceProvider)xamlServiceProvider14);
		((IDynamicResourceHandler)button).SetDynamicResource(Button.TextProperty, dynamicResource14.Key);
		button.SetValue(Element.AutomationIdProperty, "BtnContinue-DestinationAccount");
		verticalStackLayout.Children.Add(button);
		border.SetValue(Border.ContentProperty, verticalStackLayout);
		grid2.Children.Add(border);
		label3.SetValue(Grid.RowProperty, 2);
		dynamicResourceExtension15.Key = "LBTSDS";
		XamlServiceProvider xamlServiceProvider15 = new XamlServiceProvider();
		xamlServiceProvider15.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(103, 21)));
		DynamicResource dynamicResource15 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension15).ProvideValue((IServiceProvider)xamlServiceProvider15);
		((IDynamicResourceHandler)label3).SetDynamicResource(Label.TextProperty, dynamicResource15.Key);
		label3.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Start);
		label3.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		dynamicResourceExtension16.Key = "Default80";
		XamlServiceProvider xamlServiceProvider16 = new XamlServiceProvider();
		xamlServiceProvider16.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(106, 21)));
		DynamicResource dynamicResource16 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension16).ProvideValue((IServiceProvider)xamlServiceProvider16);
		((IDynamicResourceHandler)label3).SetDynamicResource(Label.TextColorProperty, dynamicResource16.Key);
		label3.SetValue(Label.FontSizeProperty, 20.0);
		label3.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label3.SetValue(View.MarginProperty, new Thickness(18.0, 10.0));
		label3.SetValue(Element.AutomationIdProperty, "LblTitle2-DestinationAccount");
		grid2.Children.Add(label3);
		border2.SetValue(Grid.RowProperty, 3);
		dynamicResourceExtension17.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider17 = new XamlServiceProvider();
		xamlServiceProvider17.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(114, 21)));
		DynamicResource dynamicResource17 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension17).ProvideValue((IServiceProvider)xamlServiceProvider17);
		((IDynamicResourceHandler)border2).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource17.Key);
		border2.SetValue(Border.StrokeShapeProperty, new RoundRectangle
		{
			CornerRadius = new CornerRadius(8.0, 8.0, 8.0, 8.0)
		});
		border2.SetValue(View.MarginProperty, new Thickness(18.0, 10.0));
		border2.SetValue(Border.PaddingProperty, new Thickness(20.0));
		collectionView.SetValue(View.MarginProperty, new Thickness(0.0, 0.0, 0.0, 0.0));
		bindingExtension7.Path = "Recipents";
		bindingExtension7.TypedBinding = new TypedBinding<DestinationAccountViewModel, IEnumerable<TransferItem>>((DestinationAccountViewModel P_0) => (P_0 != null) ? (P_0.Recipents, true) : default((IEnumerable<TransferItem>, bool)), (DestinationAccountViewModel P_0, IEnumerable<TransferItem> P_1) =>
		{
			if (P_0 != null)
			{
				P_0.Recipents = P_1;
			}
		}, new Tuple<Func<DestinationAccountViewModel, object>, string>[1]
		{
			new Tuple<Func<DestinationAccountViewModel, object>, string>((DestinationAccountViewModel P_0) => P_0, "Recipents")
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
		collectionView.SetBinding(ItemsView.ItemsSourceProperty, typedBinding7);
		collectionView.SetValue(SelectableItemsView.SelectionModeProperty, SelectionMode.None);
		dynamicResourceExtension18.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider18 = new XamlServiceProvider();
		xamlServiceProvider18.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(124, 33)));
		DynamicResource dynamicResource18 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension18).ProvideValue((IServiceProvider)xamlServiceProvider18);
		((IDynamicResourceHandler)collectionView).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource18.Key);
		collectionView.SetValue(ItemsView.VerticalScrollBarVisibilityProperty, ScrollBarVisibility.Never);
		collectionView.SetValue(VisualElement.MinimumHeightRequestProperty, 350.0);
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
		object[] array = new object[0 + 9];
		array[0] = dataTemplate;
		array[1] = collectionView;
		array[2] = scrollView;
		array[3] = stackLayout;
		array[4] = border2;
		array[5] = grid2;
		array[6] = scrollView2;
		array[7] = grid3;
		array[8] = destinationAccount;
		object[] parentValues = array;
		DestinationAccount root = destinationAccount;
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
			BindingExtension bindingExtension8 = new BindingExtension();
			BindingExtension bindingExtension9 = new BindingExtension();
			TapGestureRecognizer tapGestureRecognizer = new TapGestureRecognizer();
			StaticResourceExtension staticResourceExtension = new StaticResourceExtension();
			BindingExtension bindingExtension10 = new BindingExtension();
			Image image = new Image();
			BindingExtension bindingExtension11 = new BindingExtension();
			DynamicResourceExtension dynamicResourceExtension19 = new DynamicResourceExtension();
			Label label4 = new Label();
			BindingExtension bindingExtension12 = new BindingExtension();
			DynamicResourceExtension dynamicResourceExtension20 = new DynamicResourceExtension();
			Label label5 = new Label();
			BindingExtension bindingExtension13 = new BindingExtension();
			BindingExtension bindingExtension14 = new BindingExtension();
			DynamicResourceExtension dynamicResourceExtension21 = new DynamicResourceExtension();
			DynamicResourceExtension dynamicResourceExtension22 = new DynamicResourceExtension();
			DynamicResourceExtension dynamicResourceExtension23 = new DynamicResourceExtension();
			Badge badge = new Badge();
			Grid grid4 = new Grid();
			NameScope nameScope138 = new NameScope();
			NameScope.SetNameScope(grid4, nameScope138);
			tapGestureRecognizer.transientNamescope = nameScope138;
			image.transientNamescope = nameScope138;
			label4.transientNamescope = nameScope138;
			label5.transientNamescope = nameScope138;
			badge.transientNamescope = nameScope138;
			grid4.SetValue(View.MarginProperty, new Thickness(0.0, 0.0, 0.0, 20.0));
			grid4.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto)));
			grid4.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Auto), new ColumnDefinition(GridLength.Star), new ColumnDefinition(GridLength.Auto)));
			tapGestureRecognizer.SetValue(TapGestureRecognizer.NumberOfTapsRequiredProperty, 1);
			bindingExtension8.Path = "Command";
			bindingExtension8.TypedBinding = new TypedBinding<TransferItem, ICommand>((TransferItem P_0) => (P_0 != null) ? (P_0.Command, true) : default((ICommand, bool)), (TransferItem P_0, ICommand P_1) =>
			{
				if (P_0 != null)
				{
					P_0.Command = P_1;
				}
			}, new Tuple<Func<TransferItem, object>, string>[1]
			{
				new Tuple<Func<TransferItem, object>, string>((TransferItem P_0) => P_0, "Command")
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
			tapGestureRecognizer.SetBinding(TapGestureRecognizer.CommandProperty, typedBinding8);
			bindingExtension9.Path = ".";
			bindingExtension9.TypedBinding = new TypedBinding<TransferItem, TransferItem>((TransferItem P_0) => (P_0, true), null, null);
			bindingExtension9.TypedBinding.Mode = bindingExtension9.Mode;
			bindingExtension9.TypedBinding.Converter = bindingExtension9.Converter;
			bindingExtension9.TypedBinding.ConverterParameter = bindingExtension9.ConverterParameter;
			bindingExtension9.TypedBinding.StringFormat = bindingExtension9.StringFormat;
			bindingExtension9.TypedBinding.Source = bindingExtension9.Source;
			bindingExtension9.TypedBinding.UpdateSourceEventName = bindingExtension9.UpdateSourceEventName;
			bindingExtension9.TypedBinding.FallbackValue = bindingExtension9.FallbackValue;
			bindingExtension9.TypedBinding.TargetNullValue = bindingExtension9.TargetNullValue;
			BindingBase typedBinding9 = bindingExtension9.TypedBinding;
			tapGestureRecognizer.SetBinding(TapGestureRecognizer.CommandParameterProperty, typedBinding9);
			grid4.GestureRecognizers.Add(tapGestureRecognizer);
			image.SetValue(Grid.RowSpanProperty, 2);
			image.SetValue(Grid.ColumnProperty, 0);
			image.SetValue(VisualElement.IsVisibleProperty, new VisibilityConverter().ConvertFromInvariantString("True"));
			staticResourceExtension.Key = "stringToImageSourceConverter";
			StaticResourceExtension staticResourceExtension2 = new StaticResourceExtension
			{
				Key = "stringToImageSourceConverter"
			};
			XamlServiceProvider xamlServiceProvider19 = new XamlServiceProvider();
			Type? typeFromHandle = typeof(IProvideValueTarget);
			int num;
			object[] array2 = new object[(num = parentValues.Length) + 3];
			Array.Copy(parentValues, 0, array2, 3, num);
			array2[0] = bindingExtension10;
			array2[1] = image;
			array2[2] = grid4;
			object service;
			xamlServiceProvider19.Add(typeFromHandle, service = new SimpleValueTargetProvider(array2, typeof(BindingExtension).GetRuntimeProperty("Converter"), new NameScope[13]
			{
				nameScope138, nameScope138, nameScope138, nameScope138, nameScope136, nameScope127, nameScope126, nameScope125, nameScope118, nameScope20,
				nameScope17, nameScope13, nameScope2
			}, root));
			xamlServiceProvider19.Add(typeof(IReferenceProvider), service);
			xamlServiceProvider19.Add(typeof(IRootObjectProvider), service);
			xamlServiceProvider19.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(138, 49)));
			object converter = staticResourceExtension2.ProvideValue(xamlServiceProvider19);
			bindingExtension10.Converter = (IValueConverter)converter;
			bindingExtension10.Path = "ImageLeft";
			bindingExtension10.TypedBinding = new TypedBinding<TransferItem, string>((TransferItem P_0) => (P_0 != null) ? (P_0.ImageLeft, true) : default((string, bool)), (TransferItem P_0, string P_1) =>
			{
				if (P_0 != null)
				{
					P_0.ImageLeft = P_1;
				}
			}, new Tuple<Func<TransferItem, object>, string>[1]
			{
				new Tuple<Func<TransferItem, object>, string>((TransferItem P_0) => P_0, "ImageLeft")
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
			image.SetBinding(Image.SourceProperty, typedBinding10);
			image.SetValue(View.MarginProperty, new Thickness(0.0, 0.0, 0.0, 0.0));
			image.SetValue(VisualElement.HeightRequestProperty, 45.0);
			image.SetValue(VisualElement.MaximumWidthRequestProperty, 64.0);
			image.SetValue(Element.AutomationIdProperty, "ImgRight-DestinationAccount");
			grid4.Children.Add(image);
			label4.SetValue(Grid.RowProperty, 0);
			label4.SetValue(Grid.ColumnProperty, 1);
			bindingExtension11.Path = "Text";
			bindingExtension11.TypedBinding = new TypedBinding<TransferItem, string>((TransferItem P_0) => (P_0 != null) ? (P_0.Text, true) : default((string, bool)), (TransferItem P_0, string P_1) =>
			{
				if (P_0 != null)
				{
					P_0.Text = P_1;
				}
			}, new Tuple<Func<TransferItem, object>, string>[1]
			{
				new Tuple<Func<TransferItem, object>, string>((TransferItem P_0) => P_0, "Text")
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
			label4.SetBinding(Label.TextProperty, typedBinding11);
			label4.SetValue(Label.LineBreakModeProperty, LineBreakMode.HeadTruncation);
			label4.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
			dynamicResourceExtension19.Key = "Default100";
			XamlServiceProvider xamlServiceProvider20 = new XamlServiceProvider();
			xamlServiceProvider20.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(150, 49)));
			DynamicResource dynamicResource19 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension19).ProvideValue((IServiceProvider)xamlServiceProvider20);
			((IDynamicResourceHandler)label4).SetDynamicResource(Label.TextColorProperty, dynamicResource19.Key);
			label4.SetValue(Label.FontSizeProperty, 16.0);
			label4.SetValue(View.MarginProperty, new Thickness(10.0, 0.0));
			label4.SetValue(Label.PaddingProperty, new Thickness(0.0));
			label4.SetValue(Element.AutomationIdProperty, "LblText-DestinationAccount");
			grid4.Children.Add(label4);
			label5.SetValue(Grid.RowProperty, 2);
			label5.SetValue(Grid.ColumnProperty, 1);
			bindingExtension12.Path = "Detail";
			bindingExtension12.TypedBinding = new TypedBinding<TransferItem, string>((TransferItem P_0) => (P_0 != null) ? (P_0.Detail, true) : default((string, bool)), (TransferItem P_0, string P_1) =>
			{
				if (P_0 != null)
				{
					P_0.Detail = P_1;
				}
			}, new Tuple<Func<TransferItem, object>, string>[1]
			{
				new Tuple<Func<TransferItem, object>, string>((TransferItem P_0) => P_0, "Detail")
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
			label5.SetBinding(Label.TextProperty, typedBinding12);
			label5.SetValue(Label.LineBreakModeProperty, LineBreakMode.HeadTruncation);
			label5.SetValue(View.MarginProperty, new Thickness(10.0, 0.0));
			label5.SetValue(Label.PaddingProperty, new Thickness(0.0));
			dynamicResourceExtension20.Key = "Default80";
			XamlServiceProvider xamlServiceProvider21 = new XamlServiceProvider();
			xamlServiceProvider21.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(163, 49)));
			DynamicResource dynamicResource20 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension20).ProvideValue((IServiceProvider)xamlServiceProvider21);
			((IDynamicResourceHandler)label5).SetDynamicResource(Label.TextColorProperty, dynamicResource20.Key);
			label5.SetValue(Label.FontSizeProperty, 12.0);
			label5.SetValue(Element.AutomationIdProperty, "LblDetailText-DestinationAccount");
			grid4.Children.Add(label5);
			badge.SetValue(Grid.RowSpanProperty, 2);
			badge.SetValue(Grid.ColumnProperty, 2);
			bindingExtension13.Path = "Badge.IsVisible";
			bindingExtension13.TypedBinding = new TypedBinding<TransferItem, bool>((TransferItem P_0) =>
			{
				object obj2 = P_0;
				if (obj2 != null)
				{
					obj2 = ((ActionItem)obj2).Badge;
					if (obj2 != null)
					{
						return (((BadgeItem)obj2).IsVisible, true);
					}
				}
				return ((bool, bool))default;
			}, (TransferItem P_0, bool P_1) =>
			{
				object obj2 = P_0;
				if (obj2 != null)
				{
					obj2 = ((ActionItem)obj2).Badge;
					if (obj2 != null)
					{
						((BadgeItem)obj2).IsVisible = P_1;
					}
				}
			}, new Tuple<Func<TransferItem, object>, string>[2]
			{
				new Tuple<Func<TransferItem, object>, string>((TransferItem P_0) => P_0, "Badge"),
				new Tuple<Func<TransferItem, object>, string>((TransferItem P_0) => P_0.Badge, "IsVisible")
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
			badge.SetBinding(VisualElement.IsVisibleProperty, typedBinding13);
			badge.SetValue(View.MarginProperty, new Thickness(0.0));
			bindingExtension14.Path = "Badge.Text";
			bindingExtension14.TypedBinding = new TypedBinding<TransferItem, string>((TransferItem P_0) =>
			{
				object obj2 = P_0;
				if (obj2 != null)
				{
					obj2 = ((ActionItem)obj2).Badge;
					if (obj2 != null)
					{
						return (((BadgeItem)obj2).Text, true);
					}
				}
				return ((string, bool))default;
			}, (TransferItem P_0, string P_1) =>
			{
				object obj2 = P_0;
				if (obj2 != null)
				{
					obj2 = ((ActionItem)obj2).Badge;
					if (obj2 != null)
					{
						((BadgeItem)obj2).Text = P_1;
					}
				}
			}, new Tuple<Func<TransferItem, object>, string>[2]
			{
				new Tuple<Func<TransferItem, object>, string>((TransferItem P_0) => P_0, "Badge"),
				new Tuple<Func<TransferItem, object>, string>((TransferItem P_0) => P_0.Badge, "Text")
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
			badge.SetBinding(Badge.TextProperty, typedBinding14);
			dynamicResourceExtension21.Key = "Default10";
			XamlServiceProvider xamlServiceProvider22 = new XamlServiceProvider();
			xamlServiceProvider22.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(173, 49)));
			DynamicResource dynamicResource21 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension21).ProvideValue((IServiceProvider)xamlServiceProvider22);
			((IDynamicResourceHandler)badge).SetDynamicResource(Badge.TextColorProperty, dynamicResource21.Key);
			badge.SetValue(Badge.FontFamilyProperty, "Bold");
			badge.SetValue(Badge.FontSizeProperty, 10.0);
			dynamicResourceExtension22.Key = "Primary30";
			XamlServiceProvider xamlServiceProvider23 = new XamlServiceProvider();
			xamlServiceProvider23.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(176, 49)));
			DynamicResource dynamicResource22 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension22).ProvideValue((IServiceProvider)xamlServiceProvider23);
			((IDynamicResourceHandler)badge).SetDynamicResource(Badge.BorderColorProperty, dynamicResource22.Key);
			dynamicResourceExtension23.Key = "Primary30";
			XamlServiceProvider xamlServiceProvider24 = new XamlServiceProvider();
			xamlServiceProvider24.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(177, 49)));
			DynamicResource dynamicResource23 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension23).ProvideValue((IServiceProvider)xamlServiceProvider24);
			((IDynamicResourceHandler)badge).SetDynamicResource(Badge.BackgroundColorProperty, dynamicResource23.Key);
			badge.SetValue(Badge.SizeProperty, 65.0);
			badge.SetValue(Badge.AutoHeightSizeProperty, false);
			badge.SetValue(Badge.HeightSizeProperty, -1.0);
			badge.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Start);
			grid4.Children.Add(badge);
			return grid4;
		};
		collectionView.SetValue(ItemsView.ItemTemplateProperty, dataTemplate);
		scrollView.Content = collectionView;
		stackLayout.Children.Add(scrollView);
		border2.SetValue(Border.ContentProperty, stackLayout);
		grid2.Children.Add(border2);
		scrollView2.Content = grid2;
		grid3.Children.Add(scrollView2);
		destinationAccount.SetValue(ContentPage.ContentProperty, grid3);
	}
}
