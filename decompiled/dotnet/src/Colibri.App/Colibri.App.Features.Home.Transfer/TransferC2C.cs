using System;
using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Diagnostics.CodeAnalysis;
using System.Globalization;
using System.Windows.Input;
using Colibri.App.Controls;
using Colibri.App.Controls.Behaviors;
using Colibri.App.Controls.DataTemplates;
using Colibri.App.Models.Controls;
using Colibri.App.ViewModels.Home.Transfer;
using CommunityToolkit.Maui.Behaviors;
using CommunityToolkit.Mvvm.Input;
using Microsoft.Maui;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Controls.Internals;
using Microsoft.Maui.Controls.Shapes;
using Microsoft.Maui.Controls.Xaml;
using Microsoft.Maui.Controls.Xaml.Internals;
using Microsoft.Maui.Converters;

namespace Colibri.App.Features.Home.Transfer;

[XamlFilePath("Features/Home/Transfer/TransferC2C.xaml")]
public class TransferC2C : BasePage
{
	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Entry amountEntry;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Entry conceptEntry;

	public TransferC2C(TransferC2cViewModel vm)
	{
		InitializeComponent();
		HideTabBar();
		BindingContext = vm;
	}

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	[MemberNotNull("amountEntry")]
	[MemberNotNull("conceptEntry")]
	private void InitializeComponent()
	{
		DynamicResourceExtension dynamicResourceExtension = new DynamicResourceExtension();
		CustomNavBar customNavBar = new CustomNavBar();
		DynamicResourceExtension dynamicResourceExtension2 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension3 = new DynamicResourceExtension();
		Label label = new Label();
		DynamicResourceExtension dynamicResourceExtension4 = new DynamicResourceExtension();
		BindingExtension bindingExtension = new BindingExtension();
		BindingExtension bindingExtension2 = new BindingExtension();
		BindingExtension bindingExtension3 = new BindingExtension();
		BindingExtension bindingExtension4 = new BindingExtension();
		BindingExtension bindingExtension5 = new BindingExtension();
		TapGestureRecognizer tapGestureRecognizer = new TapGestureRecognizer();
		CustomDetailCellWithActions customDetailCellWithActions = new CustomDetailCellWithActions();
		BindingExtension bindingExtension6 = new BindingExtension();
		BindingExtension bindingExtension7 = new BindingExtension();
		BindingExtension bindingExtension8 = new BindingExtension();
		BindingExtension bindingExtension9 = new BindingExtension();
		BindingExtension bindingExtension10 = new BindingExtension();
		TapGestureRecognizer tapGestureRecognizer2 = new TapGestureRecognizer();
		CustomDetailCellWithActions customDetailCellWithActions2 = new CustomDetailCellWithActions();
		DynamicResourceExtension dynamicResourceExtension5 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension6 = new DynamicResourceExtension();
		Label label2 = new Label();
		BindingExtension bindingExtension11 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension7 = new DynamicResourceExtension();
		ReferenceExtension referenceExtension = new ReferenceExtension();
		AmountValidationBehavior amountValidationBehavior = new AmountValidationBehavior();
		Entry entry = new Entry();
		BindingExtension bindingExtension12 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension8 = new DynamicResourceExtension();
		Label label3 = new Label();
		Grid grid = new Grid();
		BindingExtension bindingExtension13 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension9 = new DynamicResourceExtension();
		MaxLengthBehavior maxLengthBehavior = new MaxLengthBehavior();
		Entry entry2 = new Entry();
		StackLayout stackLayout = new StackLayout();
		DynamicResourceExtension dynamicResourceExtension10 = new DynamicResourceExtension();
		BindingExtension bindingExtension14 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension11 = new DynamicResourceExtension();
		Button button = new Button();
		DynamicResourceExtension dynamicResourceExtension12 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension13 = new DynamicResourceExtension();
		BindingExtension bindingExtension15 = new BindingExtension();
		Button button2 = new Button();
		StackLayout stackLayout2 = new StackLayout();
		Grid grid2 = new Grid();
		Border border = new Border();
		Grid grid3 = new Grid();
		ScrollView scrollView = new ScrollView();
		Grid grid4 = new Grid();
		TransferC2C transferC2C;
		NameScope nameScope = (NameScope)(NameScope.GetNameScope(transferC2C = this) ?? new NameScope());
		NameScope.SetNameScope(transferC2C, nameScope);
		grid4.transientNamescope = nameScope;
		customNavBar.transientNamescope = nameScope;
		scrollView.transientNamescope = nameScope;
		grid3.transientNamescope = nameScope;
		label.transientNamescope = nameScope;
		border.transientNamescope = nameScope;
		grid2.transientNamescope = nameScope;
		stackLayout.transientNamescope = nameScope;
		customDetailCellWithActions.transientNamescope = nameScope;
		tapGestureRecognizer.transientNamescope = nameScope;
		customDetailCellWithActions2.transientNamescope = nameScope;
		tapGestureRecognizer2.transientNamescope = nameScope;
		grid.transientNamescope = nameScope;
		label2.transientNamescope = nameScope;
		entry.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("amountEntry", (object)entry);
		if (entry.StyleId == null)
		{
			entry.StyleId = "amountEntry";
		}
		label3.transientNamescope = nameScope;
		entry2.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("conceptEntry", (object)entry2);
		if (entry2.StyleId == null)
		{
			entry2.StyleId = "conceptEntry";
		}
		stackLayout2.transientNamescope = nameScope;
		button.transientNamescope = nameScope;
		button2.transientNamescope = nameScope;
		amountEntry = entry;
		conceptEntry = entry2;
		dynamicResourceExtension.Key = "Background";
		XamlServiceProvider xamlServiceProvider = new XamlServiceProvider();
		xamlServiceProvider.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(9, 5)));
		DynamicResource dynamicResource = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension).ProvideValue((IServiceProvider)xamlServiceProvider);
		((IDynamicResourceHandler)transferC2C).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource.Key);
		grid4.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star)));
		customNavBar.SetValue(Grid.RowProperty, 0);
		grid4.Children.Add(customNavBar);
		scrollView.SetValue(Grid.RowProperty, 1);
		scrollView.SetValue(ScrollView.PaddingProperty, new Thickness(0.0, 0.0, 0.0, 18.0));
		grid3.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star), new RowDefinition(GridLength.Auto)));
		label.SetValue(Grid.RowProperty, 0);
		dynamicResourceExtension2.Key = "AITT";
		XamlServiceProvider xamlServiceProvider2 = new XamlServiceProvider();
		xamlServiceProvider2.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(23, 20)));
		DynamicResource dynamicResource2 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension2).ProvideValue((IServiceProvider)xamlServiceProvider2);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextProperty, dynamicResource2.Key);
		label.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Center);
		label.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		dynamicResourceExtension3.Key = "Default80";
		XamlServiceProvider xamlServiceProvider3 = new XamlServiceProvider();
		xamlServiceProvider3.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(26, 20)));
		DynamicResource dynamicResource3 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension3).ProvideValue((IServiceProvider)xamlServiceProvider3);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextColorProperty, dynamicResource3.Key);
		label.SetValue(Label.FontSizeProperty, 20.0);
		label.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label.SetValue(View.MarginProperty, new Thickness(18.0, 10.0));
		label.SetValue(Element.AutomationIdProperty, "LblTitle-TransferC2C");
		grid3.Children.Add(label);
		border.SetValue(Grid.RowProperty, 1);
		dynamicResourceExtension4.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider4 = new XamlServiceProvider();
		xamlServiceProvider4.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(34, 21)));
		DynamicResource dynamicResource4 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension4).ProvideValue((IServiceProvider)xamlServiceProvider4);
		((IDynamicResourceHandler)border).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource4.Key);
		border.SetValue(Border.StrokeShapeProperty, new RoundRectangle
		{
			CornerRadius = new CornerRadius(8.0, 8.0, 8.0, 8.0)
		});
		border.SetValue(View.MarginProperty, new Thickness(18.0, 10.0));
		border.SetValue(Border.PaddingProperty, new Thickness(20.0));
		grid2.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star)));
		stackLayout.SetValue(Grid.RowProperty, 0);
		stackLayout.SetValue(StackLayout.OrientationProperty, StackOrientation.Vertical);
		bindingExtension.Path = "Origin.Text";
		bindingExtension.TypedBinding = new TypedBinding<TransferC2cViewModel, string>((TransferC2cViewModel P_0) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((TransferBaseViewModel)obj2).Origin;
				if (obj2 != null)
				{
					return (((ActionItem)obj2).Text, true);
				}
			}
			return ((string, bool))default;
		}, (TransferC2cViewModel P_0, string P_1) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((TransferBaseViewModel)obj2).Origin;
				if (obj2 != null)
				{
					((ActionItem)obj2).Text = P_1;
				}
			}
		}, new Tuple<Func<TransferC2cViewModel, object>, string>[2]
		{
			new Tuple<Func<TransferC2cViewModel, object>, string>((TransferC2cViewModel P_0) => P_0, "Origin"),
			new Tuple<Func<TransferC2cViewModel, object>, string>((TransferC2cViewModel P_0) => P_0.Origin, "Text")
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
		customDetailCellWithActions.SetBinding(CustomDetailCellWithActions.TextProperty, typedBinding);
		customDetailCellWithActions.SetValue(CustomDetailCellWithActions.TitleTextColorProperty, "Default80");
		bindingExtension2.Path = "Origin.Detail";
		bindingExtension2.TypedBinding = new TypedBinding<TransferC2cViewModel, string>((TransferC2cViewModel P_0) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((TransferBaseViewModel)obj2).Origin;
				if (obj2 != null)
				{
					return (((ActionItem)obj2).Detail, true);
				}
			}
			return ((string, bool))default;
		}, (TransferC2cViewModel P_0, string P_1) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((TransferBaseViewModel)obj2).Origin;
				if (obj2 != null)
				{
					((ActionItem)obj2).Detail = P_1;
				}
			}
		}, new Tuple<Func<TransferC2cViewModel, object>, string>[2]
		{
			new Tuple<Func<TransferC2cViewModel, object>, string>((TransferC2cViewModel P_0) => P_0, "Origin"),
			new Tuple<Func<TransferC2cViewModel, object>, string>((TransferC2cViewModel P_0) => P_0.Origin, "Detail")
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
		customDetailCellWithActions.SetBinding(CustomDetailCellWithActions.DetailProperty, typedBinding2);
		customDetailCellWithActions.SetValue(CustomDetailCellWithActions.DetailTextColorProperty, "Default100");
		bindingExtension3.Path = "Origin.ImageRight";
		bindingExtension3.TypedBinding = new TypedBinding<TransferC2cViewModel, string>((TransferC2cViewModel P_0) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((TransferBaseViewModel)obj2).Origin;
				if (obj2 != null)
				{
					return (((ActionItem)obj2).ImageRight, true);
				}
			}
			return ((string, bool))default;
		}, (TransferC2cViewModel P_0, string P_1) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((TransferBaseViewModel)obj2).Origin;
				if (obj2 != null)
				{
					((ActionItem)obj2).ImageRight = P_1;
				}
			}
		}, new Tuple<Func<TransferC2cViewModel, object>, string>[2]
		{
			new Tuple<Func<TransferC2cViewModel, object>, string>((TransferC2cViewModel P_0) => P_0, "Origin"),
			new Tuple<Func<TransferC2cViewModel, object>, string>((TransferC2cViewModel P_0) => P_0.Origin, "ImageRight")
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
		customDetailCellWithActions.SetBinding(CustomDetailCellWithActions.ImageRightProperty, typedBinding3);
		customDetailCellWithActions.SetValue(View.MarginProperty, new Thickness(0.0, -10.0, 0.0, 0.0));
		customDetailCellWithActions.SetValue(Element.AutomationIdProperty, "OriginAccount-TransferC2C");
		customDetailCellWithActions.SetValue(VisualElement.IsEnabledProperty, false);
		tapGestureRecognizer.SetValue(TapGestureRecognizer.NumberOfTapsRequiredProperty, 1);
		bindingExtension4.Path = "Origin.Command";
		bindingExtension4.TypedBinding = new TypedBinding<TransferC2cViewModel, ICommand>((TransferC2cViewModel P_0) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((TransferBaseViewModel)obj2).Origin;
				if (obj2 != null)
				{
					return (((ActionItem)obj2).Command, true);
				}
			}
			return ((ICommand, bool))default;
		}, (TransferC2cViewModel P_0, ICommand P_1) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((TransferBaseViewModel)obj2).Origin;
				if (obj2 != null)
				{
					((ActionItem)obj2).Command = P_1;
				}
			}
		}, new Tuple<Func<TransferC2cViewModel, object>, string>[2]
		{
			new Tuple<Func<TransferC2cViewModel, object>, string>((TransferC2cViewModel P_0) => P_0, "Origin"),
			new Tuple<Func<TransferC2cViewModel, object>, string>((TransferC2cViewModel P_0) => P_0.Origin, "Command")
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
		tapGestureRecognizer.SetBinding(TapGestureRecognizer.CommandProperty, typedBinding4);
		bindingExtension5.Path = ".";
		bindingExtension5.TypedBinding = new TypedBinding<TransferC2cViewModel, TransferC2cViewModel>((TransferC2cViewModel P_0) => (P_0, true), null, null);
		bindingExtension5.TypedBinding.Mode = bindingExtension5.Mode;
		bindingExtension5.TypedBinding.Converter = bindingExtension5.Converter;
		bindingExtension5.TypedBinding.ConverterParameter = bindingExtension5.ConverterParameter;
		bindingExtension5.TypedBinding.StringFormat = bindingExtension5.StringFormat;
		bindingExtension5.TypedBinding.Source = bindingExtension5.Source;
		bindingExtension5.TypedBinding.UpdateSourceEventName = bindingExtension5.UpdateSourceEventName;
		bindingExtension5.TypedBinding.FallbackValue = bindingExtension5.FallbackValue;
		bindingExtension5.TypedBinding.TargetNullValue = bindingExtension5.TargetNullValue;
		BindingBase typedBinding5 = bindingExtension5.TypedBinding;
		tapGestureRecognizer.SetBinding(TapGestureRecognizer.CommandParameterProperty, typedBinding5);
		customDetailCellWithActions.GestureRecognizers.Add(tapGestureRecognizer);
		stackLayout.Children.Add(customDetailCellWithActions);
		bindingExtension6.Path = "Destination.Text";
		bindingExtension6.TypedBinding = new TypedBinding<TransferC2cViewModel, string>((TransferC2cViewModel P_0) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((TransferBaseViewModel)obj2).Destination;
				if (obj2 != null)
				{
					return (((ActionItem)obj2).Text, true);
				}
			}
			return ((string, bool))default;
		}, (TransferC2cViewModel P_0, string P_1) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((TransferBaseViewModel)obj2).Destination;
				if (obj2 != null)
				{
					((ActionItem)obj2).Text = P_1;
				}
			}
		}, new Tuple<Func<TransferC2cViewModel, object>, string>[2]
		{
			new Tuple<Func<TransferC2cViewModel, object>, string>((TransferC2cViewModel P_0) => P_0, "Destination"),
			new Tuple<Func<TransferC2cViewModel, object>, string>((TransferC2cViewModel P_0) => P_0.Destination, "Text")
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
		customDetailCellWithActions2.SetBinding(CustomDetailCellWithActions.TextProperty, typedBinding6);
		customDetailCellWithActions2.SetValue(CustomDetailCellWithActions.TitleTextColorProperty, "Default80");
		bindingExtension7.Path = "Destination.Detail";
		bindingExtension7.TypedBinding = new TypedBinding<TransferC2cViewModel, string>((TransferC2cViewModel P_0) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((TransferBaseViewModel)obj2).Destination;
				if (obj2 != null)
				{
					return (((ActionItem)obj2).Detail, true);
				}
			}
			return ((string, bool))default;
		}, (TransferC2cViewModel P_0, string P_1) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((TransferBaseViewModel)obj2).Destination;
				if (obj2 != null)
				{
					((ActionItem)obj2).Detail = P_1;
				}
			}
		}, new Tuple<Func<TransferC2cViewModel, object>, string>[2]
		{
			new Tuple<Func<TransferC2cViewModel, object>, string>((TransferC2cViewModel P_0) => P_0, "Destination"),
			new Tuple<Func<TransferC2cViewModel, object>, string>((TransferC2cViewModel P_0) => P_0.Destination, "Detail")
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
		customDetailCellWithActions2.SetBinding(CustomDetailCellWithActions.DetailProperty, typedBinding7);
		customDetailCellWithActions2.SetValue(CustomDetailCellWithActions.DetailTextColorProperty, "Default100");
		bindingExtension8.Path = "Destination.ImageRight";
		bindingExtension8.TypedBinding = new TypedBinding<TransferC2cViewModel, string>((TransferC2cViewModel P_0) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((TransferBaseViewModel)obj2).Destination;
				if (obj2 != null)
				{
					return (((ActionItem)obj2).ImageRight, true);
				}
			}
			return ((string, bool))default;
		}, (TransferC2cViewModel P_0, string P_1) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((TransferBaseViewModel)obj2).Destination;
				if (obj2 != null)
				{
					((ActionItem)obj2).ImageRight = P_1;
				}
			}
		}, new Tuple<Func<TransferC2cViewModel, object>, string>[2]
		{
			new Tuple<Func<TransferC2cViewModel, object>, string>((TransferC2cViewModel P_0) => P_0, "Destination"),
			new Tuple<Func<TransferC2cViewModel, object>, string>((TransferC2cViewModel P_0) => P_0.Destination, "ImageRight")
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
		customDetailCellWithActions2.SetBinding(CustomDetailCellWithActions.ImageRightProperty, typedBinding8);
		customDetailCellWithActions2.SetValue(Element.AutomationIdProperty, "DestinationAccount-TransferC2C");
		tapGestureRecognizer2.SetValue(TapGestureRecognizer.NumberOfTapsRequiredProperty, 1);
		bindingExtension9.Path = "Destination.Command";
		bindingExtension9.TypedBinding = new TypedBinding<TransferC2cViewModel, ICommand>((TransferC2cViewModel P_0) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((TransferBaseViewModel)obj2).Destination;
				if (obj2 != null)
				{
					return (((ActionItem)obj2).Command, true);
				}
			}
			return ((ICommand, bool))default;
		}, (TransferC2cViewModel P_0, ICommand P_1) =>
		{
			object obj2 = P_0;
			if (obj2 != null)
			{
				obj2 = ((TransferBaseViewModel)obj2).Destination;
				if (obj2 != null)
				{
					((ActionItem)obj2).Command = P_1;
				}
			}
		}, new Tuple<Func<TransferC2cViewModel, object>, string>[2]
		{
			new Tuple<Func<TransferC2cViewModel, object>, string>((TransferC2cViewModel P_0) => P_0, "Destination"),
			new Tuple<Func<TransferC2cViewModel, object>, string>((TransferC2cViewModel P_0) => P_0.Destination, "Command")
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
		tapGestureRecognizer2.SetBinding(TapGestureRecognizer.CommandProperty, typedBinding9);
		bindingExtension10.Path = ".";
		bindingExtension10.TypedBinding = new TypedBinding<TransferC2cViewModel, TransferC2cViewModel>((TransferC2cViewModel P_0) => (P_0, true), null, null);
		bindingExtension10.TypedBinding.Mode = bindingExtension10.Mode;
		bindingExtension10.TypedBinding.Converter = bindingExtension10.Converter;
		bindingExtension10.TypedBinding.ConverterParameter = bindingExtension10.ConverterParameter;
		bindingExtension10.TypedBinding.StringFormat = bindingExtension10.StringFormat;
		bindingExtension10.TypedBinding.Source = bindingExtension10.Source;
		bindingExtension10.TypedBinding.UpdateSourceEventName = bindingExtension10.UpdateSourceEventName;
		bindingExtension10.TypedBinding.FallbackValue = bindingExtension10.FallbackValue;
		bindingExtension10.TypedBinding.TargetNullValue = bindingExtension10.TargetNullValue;
		BindingBase typedBinding10 = bindingExtension10.TypedBinding;
		tapGestureRecognizer2.SetBinding(TapGestureRecognizer.CommandParameterProperty, typedBinding10);
		customDetailCellWithActions2.GestureRecognizers.Add(tapGestureRecognizer2);
		stackLayout.Children.Add(customDetailCellWithActions2);
		grid.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Auto), new ColumnDefinition(GridLength.Star), new ColumnDefinition(GridLength.Auto)));
		grid.SetValue(Microsoft.Maui.Controls.Layout.PaddingProperty, new Thickness(0.0));
		grid.SetValue(View.MarginProperty, new Thickness(0.0, 20.0));
		label2.SetValue(Grid.ColumnProperty, 0);
		dynamicResourceExtension5.Key = "LBTAC";
		XamlServiceProvider xamlServiceProvider5 = new XamlServiceProvider();
		xamlServiceProvider5.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(79, 37)));
		DynamicResource dynamicResource5 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension5).ProvideValue((IServiceProvider)xamlServiceProvider5);
		((IDynamicResourceHandler)label2).SetDynamicResource(Label.TextProperty, dynamicResource5.Key);
		label2.SetValue(Label.FontSizeProperty, 16.0);
		label2.SetValue(View.MarginProperty, new Thickness(0.0));
		label2.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label2.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
		label2.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Center);
		label2.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Start);
		dynamicResourceExtension6.Key = "Default80";
		XamlServiceProvider xamlServiceProvider6 = new XamlServiceProvider();
		xamlServiceProvider6.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(86, 37)));
		DynamicResource dynamicResource6 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension6).ProvideValue((IServiceProvider)xamlServiceProvider6);
		((IDynamicResourceHandler)label2).SetDynamicResource(Label.TextColorProperty, dynamicResource6.Key);
		label2.SetValue(Element.AutomationIdProperty, "LblAmount-TransferC2C");
		grid.Children.Add(label2);
		entry.SetValue(Grid.ColumnProperty, 1);
		bindingExtension11.Path = "Amount";
		bindingExtension11.TypedBinding = new TypedBinding<TransferC2cViewModel, decimal>((TransferC2cViewModel P_0) => (P_0 != null) ? (P_0.Amount, true) : default((decimal, bool)), (TransferC2cViewModel P_0, decimal P_1) =>
		{
			if (P_0 != null)
			{
				P_0.Amount = P_1;
			}
		}, new Tuple<Func<TransferC2cViewModel, object>, string>[1]
		{
			new Tuple<Func<TransferC2cViewModel, object>, string>((TransferC2cViewModel P_0) => P_0, "Amount")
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
		entry.SetBinding(Entry.TextProperty, typedBinding11);
		entry.SetValue(Entry.KeyboardProperty, new KeyboardTypeConverter().ConvertFromInvariantString("Numeric"));
		entry.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		dynamicResourceExtension7.Key = "EntryStyle";
		XamlServiceProvider xamlServiceProvider7 = new XamlServiceProvider();
		xamlServiceProvider7.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(93, 41)));
		DynamicResource dynamicResource7 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension7).ProvideValue((IServiceProvider)xamlServiceProvider7);
		((IDynamicResourceHandler)entry).SetDynamicResource(VisualElement.StyleProperty, dynamicResource7.Key);
		referenceExtension.Name = "conceptEntry";
		XamlServiceProvider xamlServiceProvider8 = new XamlServiceProvider();
		Type? typeFromHandle = typeof(IProvideValueTarget);
		object[] array = new object[0 + 9];
		array[0] = entry;
		array[1] = grid;
		array[2] = stackLayout;
		array[3] = grid2;
		array[4] = border;
		array[5] = grid3;
		array[6] = scrollView;
		array[7] = grid4;
		array[8] = transferC2C;
		object service;
		xamlServiceProvider8.Add(typeFromHandle, service = new SimpleValueTargetProvider(array, SetFocusOnEntryCompletedBehavior.NextElementProperty, new NameScope[10] { nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope, nameScope }, transferC2C));
		xamlServiceProvider8.Add(typeof(IReferenceProvider), service);
		xamlServiceProvider8.Add(typeof(IRootObjectProvider), service);
		object obj = ((IMarkupExtension)referenceExtension).ProvideValue((IServiceProvider)xamlServiceProvider8);
		entry.SetValue(SetFocusOnEntryCompletedBehavior.NextElementProperty, (obj == null || !typeof(BindingBase).IsAssignableFrom(obj.GetType())) ? obj : obj);
		entry.SetValue(Entry.ReturnTypeProperty, ReturnType.Next);
		entry.SetValue(Element.AutomationIdProperty, "EntryAmount-TransferC2C");
		BindableProperty minimumValueProperty = AmountValidationBehavior.MinimumValueProperty;
		decimal.TryParse("0.01", NumberStyles.Number, CultureInfo.InvariantCulture, out var num);
		amountValidationBehavior.SetValue(minimumValueProperty, num);
		BindableProperty maximumValueProperty = AmountValidationBehavior.MaximumValueProperty;
		decimal.TryParse("9999999.99", NumberStyles.Number, CultureInfo.InvariantCulture, out var num2);
		amountValidationBehavior.SetValue(maximumValueProperty, num2);
		amountValidationBehavior.SetValue(AmountValidationBehavior.DecimalPlacesProperty, 2);
		((ICollection<Behavior>)entry.GetValue(VisualElement.BehaviorsProperty)).Add((Behavior)amountValidationBehavior);
		grid.Children.Add(entry);
		label3.SetValue(Grid.ColumnProperty, 2);
		bindingExtension12.Path = "CurrencyCode";
		bindingExtension12.TypedBinding = new TypedBinding<TransferC2cViewModel, string>((TransferC2cViewModel P_0) => (P_0 != null) ? (P_0.CurrencyCode, true) : default((string, bool)), (TransferC2cViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.CurrencyCode = P_1;
			}
		}, new Tuple<Func<TransferC2cViewModel, object>, string>[1]
		{
			new Tuple<Func<TransferC2cViewModel, object>, string>((TransferC2cViewModel P_0) => P_0, "CurrencyCode")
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
		label3.SetBinding(Label.TextProperty, typedBinding12);
		label3.SetValue(Label.FontSizeProperty, 14.0);
		label3.SetValue(View.MarginProperty, new Thickness(5.0, 0.0, 0.0, 0.0));
		label3.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label3.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.End);
		label3.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Center);
		dynamicResourceExtension8.Key = "Default80";
		XamlServiceProvider xamlServiceProvider9 = new XamlServiceProvider();
		xamlServiceProvider9.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(108, 37)));
		DynamicResource dynamicResource8 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension8).ProvideValue((IServiceProvider)xamlServiceProvider9);
		((IDynamicResourceHandler)label3).SetDynamicResource(Label.TextColorProperty, dynamicResource8.Key);
		label3.SetValue(Element.AutomationIdProperty, "LblCurrency-TransferC2C");
		grid.Children.Add(label3);
		stackLayout.Children.Add(grid);
		bindingExtension13.Path = "Concept";
		bindingExtension13.TypedBinding = new TypedBinding<TransferC2cViewModel, string>((TransferC2cViewModel P_0) => (P_0 != null) ? (P_0.Concept, true) : default((string, bool)), (TransferC2cViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.Concept = P_1;
			}
		}, new Tuple<Func<TransferC2cViewModel, object>, string>[1]
		{
			new Tuple<Func<TransferC2cViewModel, object>, string>((TransferC2cViewModel P_0) => P_0, "Concept")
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
		entry2.SetBinding(Entry.TextProperty, typedBinding13);
		entry2.SetValue(Entry.KeyboardProperty, new KeyboardTypeConverter().ConvertFromInvariantString("Text"));
		entry2.SetValue(Entry.PlaceholderProperty, "Concepto");
		dynamicResourceExtension9.Key = "EntryStyle";
		XamlServiceProvider xamlServiceProvider10 = new XamlServiceProvider();
		xamlServiceProvider10.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(116, 33)));
		DynamicResource dynamicResource9 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension9).ProvideValue((IServiceProvider)xamlServiceProvider10);
		((IDynamicResourceHandler)entry2).SetDynamicResource(VisualElement.StyleProperty, dynamicResource9.Key);
		entry2.SetValue(View.MarginProperty, new Thickness(0.0, 20.0));
		entry2.SetValue(Element.AutomationIdProperty, "EntryConcept-TransferC2C");
		maxLengthBehavior.SetValue(MaxLengthBehavior.MaxLengthProperty, 40);
		((ICollection<Behavior>)entry2.GetValue(VisualElement.BehaviorsProperty)).Add((Behavior)maxLengthBehavior);
		stackLayout.Children.Add(entry2);
		grid2.Children.Add(stackLayout);
		stackLayout2.SetValue(Grid.RowProperty, 1);
		stackLayout2.SetValue(StackLayout.OrientationProperty, StackOrientation.Vertical);
		stackLayout2.SetValue(View.VerticalOptionsProperty, LayoutOptions.End);
		button.SetValue(VisualElement.IsEnabledProperty, true);
		dynamicResourceExtension10.Key = "PrimaryButtonStyle";
		XamlServiceProvider xamlServiceProvider11 = new XamlServiceProvider();
		xamlServiceProvider11.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(131, 34)));
		DynamicResource dynamicResource10 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension10).ProvideValue((IServiceProvider)xamlServiceProvider11);
		((IDynamicResourceHandler)button).SetDynamicResource(VisualElement.StyleProperty, dynamicResource10.Key);
		bindingExtension14.Path = "ContinueCommand";
		bindingExtension14.TypedBinding = new TypedBinding<TransferC2cViewModel, IAsyncRelayCommand>((TransferC2cViewModel P_0) => (P_0 != null) ? (P_0.ContinueCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<TransferC2cViewModel, object>, string>[1]
		{
			new Tuple<Func<TransferC2cViewModel, object>, string>((TransferC2cViewModel P_0) => P_0, "ContinueCommand")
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
		button.SetBinding(Button.CommandProperty, typedBinding14);
		dynamicResourceExtension11.Key = "BNTC";
		XamlServiceProvider xamlServiceProvider12 = new XamlServiceProvider();
		xamlServiceProvider12.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(133, 34)));
		DynamicResource dynamicResource11 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension11).ProvideValue((IServiceProvider)xamlServiceProvider12);
		((IDynamicResourceHandler)button).SetDynamicResource(Button.TextProperty, dynamicResource11.Key);
		button.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		button.SetValue(Element.AutomationIdProperty, "BtnContinue-TransferC2C");
		stackLayout2.Children.Add(button);
		button2.SetValue(VisualElement.IsEnabledProperty, true);
		dynamicResourceExtension12.Key = "PrimaryOutlineButtonStyle";
		XamlServiceProvider xamlServiceProvider13 = new XamlServiceProvider();
		xamlServiceProvider13.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(139, 34)));
		DynamicResource dynamicResource12 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension12).ProvideValue((IServiceProvider)xamlServiceProvider13);
		((IDynamicResourceHandler)button2).SetDynamicResource(VisualElement.StyleProperty, dynamicResource12.Key);
		dynamicResourceExtension13.Key = "BNTCL";
		XamlServiceProvider xamlServiceProvider14 = new XamlServiceProvider();
		xamlServiceProvider14.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(140, 34)));
		DynamicResource dynamicResource13 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension13).ProvideValue((IServiceProvider)xamlServiceProvider14);
		((IDynamicResourceHandler)button2).SetDynamicResource(Button.TextProperty, dynamicResource13.Key);
		bindingExtension15.Path = "CancelCommand";
		bindingExtension15.TypedBinding = new TypedBinding<TransferC2cViewModel, IAsyncRelayCommand>((TransferC2cViewModel P_0) => (P_0 != null) ? (P_0.CancelCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<TransferC2cViewModel, object>, string>[1]
		{
			new Tuple<Func<TransferC2cViewModel, object>, string>((TransferC2cViewModel P_0) => P_0, "CancelCommand")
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
		button2.SetBinding(Button.CommandProperty, typedBinding15);
		button2.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
		button2.SetValue(Element.AutomationIdProperty, "BtnCancel-TransferC2C");
		stackLayout2.Children.Add(button2);
		grid2.Children.Add(stackLayout2);
		border.SetValue(Border.ContentProperty, grid2);
		grid3.Children.Add(border);
		scrollView.Content = grid3;
		grid4.Children.Add(scrollView);
		transferC2C.SetValue(ContentPage.ContentProperty, grid4);
	}
}
