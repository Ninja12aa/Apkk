using System;
using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Diagnostics.CodeAnalysis;
using System.Threading.Tasks;
using Colibri.App.Models.Popups;
using Colibri.App.ViewModels.Popups;
using CommunityToolkit.Maui.Views;
using CommunityToolkit.Mvvm.Input;
using Microsoft.Maui;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Controls.Internals;
using Microsoft.Maui.Controls.Xaml;
using Microsoft.Maui.Controls.Xaml.Internals;
using Microsoft.Maui.Graphics;

namespace Colibri.App.Controls.Alert;

[XamlFilePath("Controls/Alert/AlertPopup.xaml")]
public class AlertPopup : Popup<bool>
{
	private readonly AlertPopupViewModel _viewModel;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Microsoft.Maui.Controls.Label IconLabel;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Microsoft.Maui.Controls.Label TitleLabel;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Microsoft.Maui.Controls.Label MessageLabel;

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private Microsoft.Maui.Controls.Button BtnAction;

	public AlertPopup(AlertPopupConfig config)
	{
		ArgumentNullException.ThrowIfNull(config, "config");
		InitializeComponent();
		_viewModel = new AlertPopupViewModel(config)
		{
			OnActionAsync = async () =>
			{
				await CloseWithResultAsync(result: true);
			},
			OnCancelAsync = async () =>
			{
				await CloseWithResultAsync(result: false);
			}
		};
		BindingContext = _viewModel;
	}

	public AlertPopup(string message, string icon)
		: this(new AlertPopupConfig
		{
			Message = message,
			Icon = icon,
			IsConfirmation = false
		})
	{
	}

	private async Task CloseWithResultAsync(bool result)
	{
		await CloseAsync(result);
	}

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	[MemberNotNull("IconLabel")]
	[MemberNotNull("TitleLabel")]
	[MemberNotNull("MessageLabel")]
	[MemberNotNull("BtnAction")]
	private void InitializeComponent()
	{
		DynamicResourceExtension dynamicResourceExtension = new DynamicResourceExtension();
		BindingExtension bindingExtension = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension2 = new DynamicResourceExtension();
		BindingExtension bindingExtension2 = new BindingExtension();
		Microsoft.Maui.Controls.Label label = new Microsoft.Maui.Controls.Label();
		BindingExtension bindingExtension3 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension3 = new DynamicResourceExtension();
		BindingExtension bindingExtension4 = new BindingExtension();
		Microsoft.Maui.Controls.Label label2 = new Microsoft.Maui.Controls.Label();
		BindingExtension bindingExtension5 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension4 = new DynamicResourceExtension();
		BindingExtension bindingExtension6 = new BindingExtension();
		Microsoft.Maui.Controls.Label label3 = new Microsoft.Maui.Controls.Label();
		VerticalStackLayout verticalStackLayout = new VerticalStackLayout();
		DynamicResourceExtension dynamicResourceExtension5 = new DynamicResourceExtension();
		BoxView boxView = new BoxView();
		ColumnDefinition columnDefinition = new ColumnDefinition();
		ColumnDefinition columnDefinition2 = new ColumnDefinition();
		ColumnDefinition columnDefinition3 = new ColumnDefinition();
		BindingExtension bindingExtension7 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension6 = new DynamicResourceExtension();
		BindingExtension bindingExtension8 = new BindingExtension();
		BindingExtension bindingExtension9 = new BindingExtension();
		Microsoft.Maui.Controls.Button button = new Microsoft.Maui.Controls.Button();
		DynamicResourceExtension dynamicResourceExtension7 = new DynamicResourceExtension();
		BindingExtension bindingExtension10 = new BindingExtension();
		BoxView boxView2 = new BoxView();
		BindingExtension bindingExtension11 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension8 = new DynamicResourceExtension();
		BindingExtension bindingExtension12 = new BindingExtension();
		BindingExtension bindingExtension13 = new BindingExtension();
		Setter setter = new Setter();
		DataTrigger dataTrigger = new DataTrigger(typeof(Microsoft.Maui.Controls.Button));
		BindingExtension bindingExtension14 = new BindingExtension();
		Setter setter2 = new Setter();
		Setter setter3 = new Setter();
		DataTrigger dataTrigger2 = new DataTrigger(typeof(Microsoft.Maui.Controls.Button));
		Microsoft.Maui.Controls.Button button2 = new Microsoft.Maui.Controls.Button();
		Grid grid = new Grid();
		Grid grid2 = new Grid();
		VerticalStackLayout verticalStackLayout2 = new VerticalStackLayout();
		AlertPopup alertPopup;
		NameScope nameScope = (NameScope)(NameScope.GetNameScope(alertPopup = this) ?? new NameScope());
		NameScope.SetNameScope(alertPopup, nameScope);
		verticalStackLayout2.transientNamescope = nameScope;
		grid2.transientNamescope = nameScope;
		verticalStackLayout.transientNamescope = nameScope;
		label.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("IconLabel", (object)label);
		if (label.StyleId == null)
		{
			label.StyleId = "IconLabel";
		}
		label2.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("TitleLabel", (object)label2);
		if (label2.StyleId == null)
		{
			label2.StyleId = "TitleLabel";
		}
		label3.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("MessageLabel", (object)label3);
		if (label3.StyleId == null)
		{
			label3.StyleId = "MessageLabel";
		}
		boxView.transientNamescope = nameScope;
		grid.transientNamescope = nameScope;
		button.transientNamescope = nameScope;
		boxView2.transientNamescope = nameScope;
		button2.transientNamescope = nameScope;
		((INameScope)nameScope).RegisterName("BtnAction", (object)button2);
		if (button2.StyleId == null)
		{
			button2.StyleId = "BtnAction";
		}
		IconLabel = label;
		TitleLabel = label2;
		MessageLabel = label3;
		BtnAction = button2;
		alertPopup.SetValue(Popup.CanBeDismissedByTappingOutsideOfPopupProperty, false);
		alertPopup.SetValue(TemplatedView.PaddingProperty, new Thickness(0.0));
		alertPopup.SetValue(Popup.MarginProperty, new Thickness(0.0));
		grid2.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(new GridLength(1.0)), new RowDefinition(GridLength.Auto)));
		grid2.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Star)));
		dynamicResourceExtension.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider = new XamlServiceProvider();
		xamlServiceProvider.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(19, 13)));
		DynamicResource dynamicResource = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension).ProvideValue((IServiceProvider)xamlServiceProvider);
		((IDynamicResourceHandler)grid2).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource.Key);
		verticalStackLayout.SetValue(Grid.RowProperty, 0);
		verticalStackLayout.SetValue(Microsoft.Maui.Controls.Layout.PaddingProperty, new Thickness(20.0));
		verticalStackLayout.SetValue(StackBase.SpacingProperty, 8.0);
		verticalStackLayout.SetValue(View.VerticalOptionsProperty, LayoutOptions.FillAndExpand);
		label.SetValue(Microsoft.Maui.Controls.Label.FontFamilyProperty, "FASolid");
		label.SetValue(Microsoft.Maui.Controls.Label.FontSizeProperty, 28.0);
		bindingExtension.Path = "Icon";
		bindingExtension.TypedBinding = new TypedBinding<AlertPopupViewModel, string>((AlertPopupViewModel P_0) => (P_0 != null) ? (P_0.Icon, true) : default((string, bool)), (AlertPopupViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.Icon = P_1;
			}
		}, new Tuple<Func<AlertPopupViewModel, object>, string>[1]
		{
			new Tuple<Func<AlertPopupViewModel, object>, string>((AlertPopupViewModel P_0) => P_0, "Icon")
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
		dynamicResourceExtension2.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider2 = new XamlServiceProvider();
		xamlServiceProvider2.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(32, 21)));
		DynamicResource dynamicResource2 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension2).ProvideValue((IServiceProvider)xamlServiceProvider2);
		((IDynamicResourceHandler)label).SetDynamicResource(Microsoft.Maui.Controls.Label.TextColorProperty, dynamicResource2.Key);
		label.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Center);
		label.SetValue(View.MarginProperty, new Thickness(0.0, 0.0, 0.0, 5.0));
		bindingExtension2.Path = "HasIcon";
		bindingExtension2.TypedBinding = new TypedBinding<AlertPopupViewModel, bool>((AlertPopupViewModel P_0) => (P_0 != null) ? (P_0.HasIcon, true) : default((bool, bool)), null, new Tuple<Func<AlertPopupViewModel, object>, string>[1]
		{
			new Tuple<Func<AlertPopupViewModel, object>, string>((AlertPopupViewModel P_0) => P_0, "HasIcon")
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
		verticalStackLayout.Children.Add(label);
		bindingExtension3.Path = "Title";
		bindingExtension3.TypedBinding = new TypedBinding<AlertPopupViewModel, string>((AlertPopupViewModel P_0) => (P_0 != null) ? (P_0.Title, true) : default((string, bool)), (AlertPopupViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.Title = P_1;
			}
		}, new Tuple<Func<AlertPopupViewModel, object>, string>[1]
		{
			new Tuple<Func<AlertPopupViewModel, object>, string>((AlertPopupViewModel P_0) => P_0, "Title")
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
		label2.SetBinding(Microsoft.Maui.Controls.Label.TextProperty, typedBinding3);
		label2.SetValue(Microsoft.Maui.Controls.Label.FontSizeProperty, 16.0);
		label2.SetValue(Microsoft.Maui.Controls.Label.FontAttributesProperty, FontAttributes.Bold);
		dynamicResourceExtension3.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider3 = new XamlServiceProvider();
		xamlServiceProvider3.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(42, 21)));
		DynamicResource dynamicResource3 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension3).ProvideValue((IServiceProvider)xamlServiceProvider3);
		((IDynamicResourceHandler)label2).SetDynamicResource(Microsoft.Maui.Controls.Label.TextColorProperty, dynamicResource3.Key);
		label2.SetValue(Microsoft.Maui.Controls.Label.HorizontalTextAlignmentProperty, TextAlignment.Center);
		label2.SetValue(Microsoft.Maui.Controls.Label.LineBreakModeProperty, LineBreakMode.WordWrap);
		label2.SetValue(View.VerticalOptionsProperty, LayoutOptions.FillAndExpand);
		bindingExtension4.Path = "HasTitle";
		bindingExtension4.TypedBinding = new TypedBinding<AlertPopupViewModel, bool>((AlertPopupViewModel P_0) => (P_0 != null) ? (P_0.HasTitle, true) : default((bool, bool)), null, new Tuple<Func<AlertPopupViewModel, object>, string>[1]
		{
			new Tuple<Func<AlertPopupViewModel, object>, string>((AlertPopupViewModel P_0) => P_0, "HasTitle")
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
		label2.SetBinding(VisualElement.IsVisibleProperty, typedBinding4);
		verticalStackLayout.Children.Add(label2);
		bindingExtension5.Path = "Message";
		bindingExtension5.TypedBinding = new TypedBinding<AlertPopupViewModel, string>((AlertPopupViewModel P_0) => (P_0 != null) ? (P_0.Message, true) : default((string, bool)), (AlertPopupViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.Message = P_1;
			}
		}, new Tuple<Func<AlertPopupViewModel, object>, string>[1]
		{
			new Tuple<Func<AlertPopupViewModel, object>, string>((AlertPopupViewModel P_0) => P_0, "Message")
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
		label3.SetBinding(Microsoft.Maui.Controls.Label.TextProperty, typedBinding5);
		label3.SetValue(Microsoft.Maui.Controls.Label.FontSizeProperty, 14.0);
		dynamicResourceExtension4.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider4 = new XamlServiceProvider();
		xamlServiceProvider4.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(52, 21)));
		DynamicResource dynamicResource4 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension4).ProvideValue((IServiceProvider)xamlServiceProvider4);
		((IDynamicResourceHandler)label3).SetDynamicResource(Microsoft.Maui.Controls.Label.TextColorProperty, dynamicResource4.Key);
		label3.SetValue(Microsoft.Maui.Controls.Label.HorizontalTextAlignmentProperty, TextAlignment.Center);
		label3.SetValue(Microsoft.Maui.Controls.Label.LineBreakModeProperty, LineBreakMode.WordWrap);
		label3.SetValue(View.VerticalOptionsProperty, LayoutOptions.FillAndExpand);
		bindingExtension6.Path = "HasMessage";
		bindingExtension6.TypedBinding = new TypedBinding<AlertPopupViewModel, bool>((AlertPopupViewModel P_0) => (P_0 != null) ? (P_0.HasMessage, true) : default((bool, bool)), null, new Tuple<Func<AlertPopupViewModel, object>, string>[1]
		{
			new Tuple<Func<AlertPopupViewModel, object>, string>((AlertPopupViewModel P_0) => P_0, "HasMessage")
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
		label3.SetBinding(VisualElement.IsVisibleProperty, typedBinding6);
		verticalStackLayout.Children.Add(label3);
		grid2.Children.Add(verticalStackLayout);
		boxView.SetValue(Grid.RowProperty, 1);
		dynamicResourceExtension5.Key = "Default40";
		XamlServiceProvider xamlServiceProvider5 = new XamlServiceProvider();
		xamlServiceProvider5.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(61, 17)));
		DynamicResource dynamicResource5 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension5).ProvideValue((IServiceProvider)xamlServiceProvider5);
		((IDynamicResourceHandler)boxView).SetDynamicResource(BoxView.ColorProperty, dynamicResource5.Key);
		boxView.SetValue(VisualElement.HeightRequestProperty, 1.0);
		boxView.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Fill);
		boxView.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		grid2.Children.Add(boxView);
		grid.SetValue(Grid.RowProperty, 2);
		grid.SetValue(Grid.ColumnSpacingProperty, 0.0);
		grid.SetValue(Grid.RowSpacingProperty, 0.0);
		grid.SetValue(Microsoft.Maui.Controls.Layout.PaddingProperty, new Thickness(0.0));
		grid.SetValue(View.VerticalOptionsProperty, LayoutOptions.Fill);
		columnDefinition.SetValue(ColumnDefinition.WidthProperty, GridLength.Star);
		((DefinitionCollection<ColumnDefinition>)grid.GetValue(Grid.ColumnDefinitionsProperty)).Add(columnDefinition);
		columnDefinition2.SetValue(ColumnDefinition.WidthProperty, GridLength.Auto);
		((DefinitionCollection<ColumnDefinition>)grid.GetValue(Grid.ColumnDefinitionsProperty)).Add(columnDefinition2);
		columnDefinition3.SetValue(ColumnDefinition.WidthProperty, GridLength.Star);
		((DefinitionCollection<ColumnDefinition>)grid.GetValue(Grid.ColumnDefinitionsProperty)).Add(columnDefinition3);
		button.SetValue(Grid.ColumnProperty, 0);
		bindingExtension7.Path = "CancelText";
		bindingExtension7.TypedBinding = new TypedBinding<AlertPopupViewModel, string>((AlertPopupViewModel P_0) => (P_0 != null) ? (P_0.CancelText, true) : default((string, bool)), (AlertPopupViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.CancelText = P_1;
			}
		}, new Tuple<Func<AlertPopupViewModel, object>, string>[1]
		{
			new Tuple<Func<AlertPopupViewModel, object>, string>((AlertPopupViewModel P_0) => P_0, "CancelText")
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
		button.SetBinding(Microsoft.Maui.Controls.Button.TextProperty, typedBinding7);
		dynamicResourceExtension6.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider6 = new XamlServiceProvider();
		xamlServiceProvider6.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(81, 21)));
		DynamicResource dynamicResource6 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension6).ProvideValue((IServiceProvider)xamlServiceProvider6);
		((IDynamicResourceHandler)button).SetDynamicResource(Microsoft.Maui.Controls.Button.TextColorProperty, dynamicResource6.Key);
		button.SetValue(Microsoft.Maui.Controls.Button.FontSizeProperty, 14.0);
		button.SetValue(Microsoft.Maui.Controls.Button.FontAttributesProperty, FontAttributes.Bold);
		button.SetValue(VisualElement.BackgroundColorProperty, Colors.Transparent);
		button.SetValue(Microsoft.Maui.Controls.Button.BorderWidthProperty, 0.0);
		button.SetValue(Microsoft.Maui.Controls.Button.CornerRadiusProperty, 0);
		button.SetValue(Microsoft.Maui.Controls.Button.PaddingProperty, new Thickness(10.0));
		button.SetValue(VisualElement.MinimumHeightRequestProperty, 44.0);
		button.SetValue(View.VerticalOptionsProperty, LayoutOptions.Fill);
		bindingExtension8.Path = "CancelCommandCommand";
		bindingExtension8.TypedBinding = new TypedBinding<AlertPopupViewModel, IAsyncRelayCommand>((AlertPopupViewModel P_0) => (P_0 != null) ? (P_0.CancelCommandCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<AlertPopupViewModel, object>, string>[1]
		{
			new Tuple<Func<AlertPopupViewModel, object>, string>((AlertPopupViewModel P_0) => P_0, "CancelCommandCommand")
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
		button.SetBinding(Microsoft.Maui.Controls.Button.CommandProperty, typedBinding8);
		bindingExtension9.Path = "HasCancelButton";
		bindingExtension9.TypedBinding = new TypedBinding<AlertPopupViewModel, bool>((AlertPopupViewModel P_0) => (P_0 != null) ? (P_0.HasCancelButton, true) : default((bool, bool)), null, new Tuple<Func<AlertPopupViewModel, object>, string>[1]
		{
			new Tuple<Func<AlertPopupViewModel, object>, string>((AlertPopupViewModel P_0) => P_0, "HasCancelButton")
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
		button.SetBinding(VisualElement.IsVisibleProperty, typedBinding9);
		button.SetValue(Microsoft.Maui.Controls.Button.LineBreakModeProperty, LineBreakMode.WordWrap);
		grid.Children.Add(button);
		boxView2.SetValue(Grid.ColumnProperty, 1);
		dynamicResourceExtension7.Key = "Default40";
		XamlServiceProvider xamlServiceProvider7 = new XamlServiceProvider();
		xamlServiceProvider7.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(97, 21)));
		DynamicResource dynamicResource7 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension7).ProvideValue((IServiceProvider)xamlServiceProvider7);
		((IDynamicResourceHandler)boxView2).SetDynamicResource(BoxView.ColorProperty, dynamicResource7.Key);
		boxView2.SetValue(VisualElement.WidthRequestProperty, 1.0);
		boxView2.SetValue(View.VerticalOptionsProperty, LayoutOptions.Fill);
		bindingExtension10.Path = "HasCancelButton";
		bindingExtension10.TypedBinding = new TypedBinding<AlertPopupViewModel, bool>((AlertPopupViewModel P_0) => (P_0 != null) ? (P_0.HasCancelButton, true) : default((bool, bool)), null, new Tuple<Func<AlertPopupViewModel, object>, string>[1]
		{
			new Tuple<Func<AlertPopupViewModel, object>, string>((AlertPopupViewModel P_0) => P_0, "HasCancelButton")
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
		boxView2.SetBinding(VisualElement.IsVisibleProperty, typedBinding10);
		grid.Children.Add(boxView2);
		bindingExtension11.Path = "ActionText";
		bindingExtension11.TypedBinding = new TypedBinding<AlertPopupViewModel, string>((AlertPopupViewModel P_0) => (P_0 != null) ? (P_0.ActionText, true) : default((string, bool)), (AlertPopupViewModel P_0, string P_1) =>
		{
			if (P_0 != null)
			{
				P_0.ActionText = P_1;
			}
		}, new Tuple<Func<AlertPopupViewModel, object>, string>[1]
		{
			new Tuple<Func<AlertPopupViewModel, object>, string>((AlertPopupViewModel P_0) => P_0, "ActionText")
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
		button2.SetBinding(Microsoft.Maui.Controls.Button.TextProperty, typedBinding11);
		dynamicResourceExtension8.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider8 = new XamlServiceProvider();
		xamlServiceProvider8.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(105, 21)));
		DynamicResource dynamicResource8 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension8).ProvideValue((IServiceProvider)xamlServiceProvider8);
		((IDynamicResourceHandler)button2).SetDynamicResource(Microsoft.Maui.Controls.Button.TextColorProperty, dynamicResource8.Key);
		button2.SetValue(Microsoft.Maui.Controls.Button.FontSizeProperty, 14.0);
		button2.SetValue(Microsoft.Maui.Controls.Button.FontAttributesProperty, FontAttributes.Bold);
		button2.SetValue(VisualElement.BackgroundColorProperty, Colors.Transparent);
		button2.SetValue(Microsoft.Maui.Controls.Button.BorderWidthProperty, 0.0);
		button2.SetValue(Microsoft.Maui.Controls.Button.CornerRadiusProperty, 0);
		button2.SetValue(Microsoft.Maui.Controls.Button.PaddingProperty, new Thickness(10.0));
		button2.SetValue(VisualElement.MinimumHeightRequestProperty, 44.0);
		button2.SetValue(View.VerticalOptionsProperty, LayoutOptions.Fill);
		bindingExtension12.Path = "ActionCommandCommand";
		bindingExtension12.TypedBinding = new TypedBinding<AlertPopupViewModel, IAsyncRelayCommand>((AlertPopupViewModel P_0) => (P_0 != null) ? (P_0.ActionCommandCommand, true) : default((IAsyncRelayCommand, bool)), null, new Tuple<Func<AlertPopupViewModel, object>, string>[1]
		{
			new Tuple<Func<AlertPopupViewModel, object>, string>((AlertPopupViewModel P_0) => P_0, "ActionCommandCommand")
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
		button2.SetBinding(Microsoft.Maui.Controls.Button.CommandProperty, typedBinding12);
		button2.SetValue(Microsoft.Maui.Controls.Button.LineBreakModeProperty, LineBreakMode.WordWrap);
		bindingExtension13.Path = "HasCancelButton";
		bindingExtension13.TypedBinding = new TypedBinding<AlertPopupViewModel, bool>((AlertPopupViewModel P_0) => (P_0 != null) ? (P_0.HasCancelButton, true) : default((bool, bool)), null, new Tuple<Func<AlertPopupViewModel, object>, string>[1]
		{
			new Tuple<Func<AlertPopupViewModel, object>, string>((AlertPopupViewModel P_0) => P_0, "HasCancelButton")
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
		dataTrigger.Binding = typedBinding13;
		dataTrigger.Value = "True";
		setter.Property = Grid.ColumnProperty;
		setter.Value = "2";
		setter.Value = 2;
		dataTrigger.Setters.Add(setter);
		((ICollection<TriggerBase>)button2.GetValue(VisualElement.TriggersProperty)).Add((TriggerBase)dataTrigger);
		bindingExtension14.Path = "HasCancelButton";
		bindingExtension14.TypedBinding = new TypedBinding<AlertPopupViewModel, bool>((AlertPopupViewModel P_0) => (P_0 != null) ? (P_0.HasCancelButton, true) : default((bool, bool)), null, new Tuple<Func<AlertPopupViewModel, object>, string>[1]
		{
			new Tuple<Func<AlertPopupViewModel, object>, string>((AlertPopupViewModel P_0) => P_0, "HasCancelButton")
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
		dataTrigger2.Binding = typedBinding14;
		dataTrigger2.Value = "False";
		setter2.Property = Grid.ColumnProperty;
		setter2.Value = "0";
		setter2.Value = 0;
		dataTrigger2.Setters.Add(setter2);
		setter3.Property = Grid.ColumnSpanProperty;
		setter3.Value = "3";
		setter3.Value = 3;
		dataTrigger2.Setters.Add(setter3);
		((ICollection<TriggerBase>)button2.GetValue(VisualElement.TriggersProperty)).Add((TriggerBase)dataTrigger2);
		grid.Children.Add(button2);
		grid2.Children.Add(grid);
		verticalStackLayout2.Children.Add(grid2);
		alertPopup.SetValue(ContentView.ContentProperty, verticalStackLayout2);
	}
}
