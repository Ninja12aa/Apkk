using System;
using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Collections.ObjectModel;
using System.Runtime.CompilerServices;
using System.Windows.Input;
using Colibri.App.Controls.Label;
using Colibri.App.Controls.RadioButton;
using Colibri.App.Models.Home;
using Colibri.App.ViewModels.Movements.Clarifications;
using Microsoft.Maui;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Controls.Internals;
using Microsoft.Maui.Controls.Xaml;
using Microsoft.Maui.Controls.Xaml.Internals;

namespace Colibri.App.Features.Movements.Clarifications;

[XamlFilePath("Features/Movements/Clarifications/DuplicateChargesBottomSheet.xaml")]
public class DuplicateChargesBottomSheet : BasePage
{
	[CompilerGenerated]
	private sealed class _003CInitializeComponent_003E_anonXamlCDataTemplate_12
	{
		internal object[] parentValues;

		internal DuplicateChargesBottomSheet root;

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

		internal NameScope _scope64;

		internal NameScope _scope65;

		internal NameScope _scope66;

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
			NameScope nameScope65 = _scope64;
			NameScope nameScope66 = _scope65;
			NameScope nameScope67 = _scope66;
			DynamicResourceExtension dynamicResourceExtension = new DynamicResourceExtension();
			RowDefinition rowDefinition = new RowDefinition();
			RowDefinition rowDefinition2 = new RowDefinition();
			RowDefinition rowDefinition3 = new RowDefinition();
			ColumnDefinition columnDefinition = new ColumnDefinition();
			ColumnDefinition columnDefinition2 = new ColumnDefinition();
			ColumnDefinition columnDefinition3 = new ColumnDefinition();
			BindingExtension bindingExtension = new BindingExtension();
			BindingExtension bindingExtension2 = new BindingExtension();
			TapGestureRecognizer tapGestureRecognizer = new TapGestureRecognizer();
			BindingExtension bindingExtension3 = new BindingExtension();
			CustomRadioButton customRadioButton = new CustomRadioButton();
			BindingExtension bindingExtension4 = new BindingExtension();
			DynamicResourceExtension dynamicResourceExtension2 = new DynamicResourceExtension();
			BindingExtension bindingExtension5 = new BindingExtension();
			Setter setter = new Setter();
			DataTrigger dataTrigger = new DataTrigger(typeof(Label));
			Label label = new Label();
			BindingExtension bindingExtension6 = new BindingExtension();
			BindingExtension bindingExtension7 = new BindingExtension();
			BindingExtension bindingExtension8 = new BindingExtension();
			BalanceLabel balanceLabel = new BalanceLabel();
			DynamicResourceExtension dynamicResourceExtension3 = new DynamicResourceExtension();
			BoxView boxView = new BoxView();
			Grid grid = new Grid();
			ViewCell viewCell = new ViewCell();
			NameScope nameScope68 = new NameScope();
			NameScope.SetNameScope(viewCell, nameScope68);
			grid.transientNamescope = nameScope68;
			tapGestureRecognizer.transientNamescope = nameScope68;
			customRadioButton.transientNamescope = nameScope68;
			label.transientNamescope = nameScope68;
			balanceLabel.transientNamescope = nameScope68;
			boxView.transientNamescope = nameScope68;
			grid.SetValue(Microsoft.Maui.Controls.Layout.PaddingProperty, new Thickness(10.0));
			dynamicResourceExtension.Key = "BgFrameContent";
			XamlServiceProvider xamlServiceProvider = new XamlServiceProvider();
			xamlServiceProvider.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(76, 37)));
			DynamicResource dynamicResource = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension).ProvideValue((IServiceProvider)xamlServiceProvider);
			((IDynamicResourceHandler)grid).SetDynamicResource(VisualElement.BackgroundProperty, dynamicResource.Key);
			rowDefinition.SetValue(RowDefinition.HeightProperty, GridLength.Auto);
			((DefinitionCollection<RowDefinition>)grid.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition);
			rowDefinition2.SetValue(RowDefinition.HeightProperty, GridLength.Auto);
			((DefinitionCollection<RowDefinition>)grid.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition2);
			rowDefinition3.SetValue(RowDefinition.HeightProperty, GridLength.Auto);
			((DefinitionCollection<RowDefinition>)grid.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition3);
			columnDefinition.SetValue(ColumnDefinition.WidthProperty, GridLength.Auto);
			((DefinitionCollection<ColumnDefinition>)grid.GetValue(Grid.ColumnDefinitionsProperty)).Add(columnDefinition);
			columnDefinition2.SetValue(ColumnDefinition.WidthProperty, GridLength.Star);
			((DefinitionCollection<ColumnDefinition>)grid.GetValue(Grid.ColumnDefinitionsProperty)).Add(columnDefinition2);
			columnDefinition3.SetValue(ColumnDefinition.WidthProperty, GridLength.Auto);
			((DefinitionCollection<ColumnDefinition>)grid.GetValue(Grid.ColumnDefinitionsProperty)).Add(columnDefinition3);
			tapGestureRecognizer.SetValue(TapGestureRecognizer.NumberOfTapsRequiredProperty, 1);
			bindingExtension.Path = "DuplicateMovementCommand";
			bindingExtension.TypedBinding = new TypedBinding<DuplicateMovement, ICommand>((DuplicateMovement P_0) => (P_0 != null) ? (P_0.DuplicateMovementCommand, true) : default((ICommand, bool)), (DuplicateMovement P_0, ICommand P_1) =>
			{
				if (P_0 != null)
				{
					P_0.DuplicateMovementCommand = P_1;
				}
			}, new Tuple<Func<DuplicateMovement, object>, string>[1]
			{
				new Tuple<Func<DuplicateMovement, object>, string>((DuplicateMovement P_0) => P_0, "DuplicateMovementCommand")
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
			bindingExtension2.Path = ".";
			bindingExtension2.TypedBinding = new TypedBinding<DuplicateMovement, DuplicateMovement>((DuplicateMovement P_0) => (P_0, true), null, null);
			bindingExtension2.TypedBinding.Mode = bindingExtension2.Mode;
			bindingExtension2.TypedBinding.Converter = bindingExtension2.Converter;
			bindingExtension2.TypedBinding.ConverterParameter = bindingExtension2.ConverterParameter;
			bindingExtension2.TypedBinding.StringFormat = bindingExtension2.StringFormat;
			bindingExtension2.TypedBinding.Source = bindingExtension2.Source;
			bindingExtension2.TypedBinding.UpdateSourceEventName = bindingExtension2.UpdateSourceEventName;
			bindingExtension2.TypedBinding.FallbackValue = bindingExtension2.FallbackValue;
			bindingExtension2.TypedBinding.TargetNullValue = bindingExtension2.TargetNullValue;
			BindingBase typedBinding2 = bindingExtension2.TypedBinding;
			tapGestureRecognizer.SetBinding(TapGestureRecognizer.CommandParameterProperty, typedBinding2);
			grid.GestureRecognizers.Add(tapGestureRecognizer);
			customRadioButton.SetValue(VisualElement.IsVisibleProperty, new VisibilityConverter().ConvertFromInvariantString("False"));
			customRadioButton.SetValue(Grid.RowProperty, 0);
			customRadioButton.SetValue(TemplatedView.PaddingProperty, new Thickness(0.0, 0.0));
			customRadioButton.SetValue(Grid.ColumnProperty, 0);
			bindingExtension3.Path = "IsSelected";
			bindingExtension3.TypedBinding = new TypedBinding<DuplicateMovement, bool>((DuplicateMovement P_0) => (P_0 != null) ? (P_0.IsSelected, true) : default((bool, bool)), (DuplicateMovement P_0, bool P_1) =>
			{
				if (P_0 != null)
				{
					P_0.IsSelected = P_1;
				}
			}, new Tuple<Func<DuplicateMovement, object>, string>[1]
			{
				new Tuple<Func<DuplicateMovement, object>, string>((DuplicateMovement P_0) => P_0, "IsSelected")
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
			customRadioButton.SetBinding(RadioButton.IsCheckedProperty, typedBinding3);
			customRadioButton.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
			grid.Children.Add(customRadioButton);
			label.SetValue(Grid.RowProperty, 0);
			label.SetValue(Grid.RowSpanProperty, 2);
			label.SetValue(Grid.ColumnProperty, 1);
			label.SetValue(View.MarginProperty, new Thickness(0.0));
			bindingExtension4.Path = "Movement.Description";
			bindingExtension4.TypedBinding = new TypedBinding<DuplicateMovement, string>((DuplicateMovement P_0) =>
			{
				object obj = P_0;
				if (obj != null)
				{
					obj = ((DuplicateMovement)obj).Movement;
					if (obj != null)
					{
						return (((Movement)obj).Description, true);
					}
				}
				return ((string, bool))default;
			}, (DuplicateMovement P_0, string P_1) =>
			{
				object obj = P_0;
				if (obj != null)
				{
					obj = ((DuplicateMovement)obj).Movement;
					if (obj != null)
					{
						((Movement)obj).Description = P_1;
					}
				}
			}, new Tuple<Func<DuplicateMovement, object>, string>[2]
			{
				new Tuple<Func<DuplicateMovement, object>, string>((DuplicateMovement P_0) => P_0, "Movement"),
				new Tuple<Func<DuplicateMovement, object>, string>((DuplicateMovement P_0) => P_0.Movement, "Description")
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
			label.SetBinding(Label.TextProperty, typedBinding4);
			dynamicResourceExtension2.Key = "Default80";
			XamlServiceProvider xamlServiceProvider2 = new XamlServiceProvider();
			xamlServiceProvider2.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(101, 41)));
			DynamicResource dynamicResource2 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension2).ProvideValue((IServiceProvider)xamlServiceProvider2);
			((IDynamicResourceHandler)label).SetDynamicResource(Label.TextColorProperty, dynamicResource2.Key);
			label.SetValue(Label.FontSizeProperty, 14.0);
			label.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
			label.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Start);
			label.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
			label.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
			label.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Center);
			bindingExtension5.Path = "IsItalic";
			XamlServiceProvider xamlServiceProvider3 = new XamlServiceProvider();
			Type? typeFromHandle = typeof(IXamlTypeResolver);
			XmlNamespaceResolver xmlNamespaceResolver = new XmlNamespaceResolver();
			xmlNamespaceResolver.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
			xmlNamespaceResolver.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
			xmlNamespaceResolver.Add("local", "clr-namespace:Colibri.App.Features");
			xmlNamespaceResolver.Add("vm", "clr-namespace:Colibri.App.ViewModels.Movements.Clarifications");
			xmlNamespaceResolver.Add("vmm", "clr-namespace:Colibri.App.Models.Home");
			xmlNamespaceResolver.Add("icons", "clr-namespace:Colibri.App.Models");
			xmlNamespaceResolver.Add("lblControls", "clr-namespace:Colibri.App.Controls.Label");
			xmlNamespaceResolver.Add("rbControls", "clr-namespace:Colibri.App.Controls.RadioButton");
			xamlServiceProvider3.Add(typeFromHandle, new XamlTypeResolver(xmlNamespaceResolver, typeof(_003CInitializeComponent_003E_anonXamlCDataTemplate_12).Assembly));
			BindingBase binding = ((IMarkupExtension<BindingBase>)bindingExtension5).ProvideValue((IServiceProvider)xamlServiceProvider3);
			dataTrigger.Binding = binding;
			dataTrigger.Value = "True";
			setter.Property = Label.FontAttributesProperty;
			setter.Value = "Italic";
			setter.Value = FontAttributes.Italic;
			dataTrigger.Setters.Add(setter);
			((ICollection<TriggerBase>)label.GetValue(VisualElement.TriggersProperty)).Add((TriggerBase)dataTrigger);
			grid.Children.Add(label);
			balanceLabel.SetValue(Grid.RowProperty, 0);
			balanceLabel.SetValue(Grid.RowSpanProperty, 2);
			balanceLabel.SetValue(Grid.ColumnProperty, 2);
			balanceLabel.SetValue(View.MarginProperty, new Thickness(0.0));
			balanceLabel.SetValue(BalanceLabel.DefaultFontProperty, true);
			bindingExtension6.Path = "Movement.Balance";
			bindingExtension6.TypedBinding = new TypedBinding<DuplicateMovement, decimal>((DuplicateMovement P_0) =>
			{
				object obj = P_0;
				if (obj != null)
				{
					obj = ((DuplicateMovement)obj).Movement;
					if (obj != null)
					{
						return (((Movement)obj).Balance, true);
					}
				}
				return ((decimal, bool))default;
			}, (DuplicateMovement P_0, decimal P_1) =>
			{
				object obj = P_0;
				if (obj != null)
				{
					obj = ((DuplicateMovement)obj).Movement;
					if (obj != null)
					{
						((Movement)obj).Balance = P_1;
					}
				}
			}, new Tuple<Func<DuplicateMovement, object>, string>[2]
			{
				new Tuple<Func<DuplicateMovement, object>, string>((DuplicateMovement P_0) => P_0, "Movement"),
				new Tuple<Func<DuplicateMovement, object>, string>((DuplicateMovement P_0) => P_0.Movement, "Balance")
			});
			bindingExtension6.TypedBinding.Mode = bindingExtension6.Mode;
			bindingExtension6.TypedBinding.Converter = bindingExtension6.Converter;
			bindingExtension6.TypedBinding.ConverterParameter = bindingExtension6.ConverterParameter;
			bindingExtension6.TypedBinding.StringFormat = bindingExtension6.StringFormat;
			bindingExtension6.TypedBinding.Source = bindingExtension6.Source;
			bindingExtension6.TypedBinding.UpdateSourceEventName = bindingExtension6.UpdateSourceEventName;
			bindingExtension6.TypedBinding.FallbackValue = bindingExtension6.FallbackValue;
			bindingExtension6.TypedBinding.TargetNullValue = bindingExtension6.TargetNullValue;
			BindingBase typedBinding5 = bindingExtension6.TypedBinding;
			balanceLabel.SetBinding(BalanceLabel.BalanceValueProperty, typedBinding5);
			bindingExtension7.Path = "MovementType";
			XamlServiceProvider xamlServiceProvider4 = new XamlServiceProvider();
			Type? typeFromHandle2 = typeof(IXamlTypeResolver);
			XmlNamespaceResolver xmlNamespaceResolver2 = new XmlNamespaceResolver();
			xmlNamespaceResolver2.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
			xmlNamespaceResolver2.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
			xmlNamespaceResolver2.Add("local", "clr-namespace:Colibri.App.Features");
			xmlNamespaceResolver2.Add("vm", "clr-namespace:Colibri.App.ViewModels.Movements.Clarifications");
			xmlNamespaceResolver2.Add("vmm", "clr-namespace:Colibri.App.Models.Home");
			xmlNamespaceResolver2.Add("icons", "clr-namespace:Colibri.App.Models");
			xmlNamespaceResolver2.Add("lblControls", "clr-namespace:Colibri.App.Controls.Label");
			xmlNamespaceResolver2.Add("rbControls", "clr-namespace:Colibri.App.Controls.RadioButton");
			xamlServiceProvider4.Add(typeFromHandle2, new XamlTypeResolver(xmlNamespaceResolver2, typeof(_003CInitializeComponent_003E_anonXamlCDataTemplate_12).Assembly));
			BindingBase binding2 = ((IMarkupExtension<BindingBase>)bindingExtension7).ProvideValue((IServiceProvider)xamlServiceProvider4);
			balanceLabel.SetBinding(BalanceLabel.IsExitProperty, binding2);
			bindingExtension8.Path = "Status";
			XamlServiceProvider xamlServiceProvider5 = new XamlServiceProvider();
			Type? typeFromHandle3 = typeof(IXamlTypeResolver);
			XmlNamespaceResolver xmlNamespaceResolver3 = new XmlNamespaceResolver();
			xmlNamespaceResolver3.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
			xmlNamespaceResolver3.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
			xmlNamespaceResolver3.Add("local", "clr-namespace:Colibri.App.Features");
			xmlNamespaceResolver3.Add("vm", "clr-namespace:Colibri.App.ViewModels.Movements.Clarifications");
			xmlNamespaceResolver3.Add("vmm", "clr-namespace:Colibri.App.Models.Home");
			xmlNamespaceResolver3.Add("icons", "clr-namespace:Colibri.App.Models");
			xmlNamespaceResolver3.Add("lblControls", "clr-namespace:Colibri.App.Controls.Label");
			xmlNamespaceResolver3.Add("rbControls", "clr-namespace:Colibri.App.Controls.RadioButton");
			xamlServiceProvider5.Add(typeFromHandle3, new XamlTypeResolver(xmlNamespaceResolver3, typeof(_003CInitializeComponent_003E_anonXamlCDataTemplate_12).Assembly));
			BindingBase binding3 = ((IMarkupExtension<BindingBase>)bindingExtension8).ProvideValue((IServiceProvider)xamlServiceProvider5);
			balanceLabel.SetBinding(BalanceLabel.StatusBalanceProperty, binding3);
			balanceLabel.SetValue(View.HorizontalOptionsProperty, LayoutOptions.End);
			balanceLabel.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
			grid.Children.Add(balanceLabel);
			boxView.SetValue(Grid.RowProperty, 3);
			boxView.SetValue(Grid.ColumnSpanProperty, 3);
			boxView.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
			dynamicResourceExtension3.Key = "LineStyle";
			XamlServiceProvider xamlServiceProvider6 = new XamlServiceProvider();
			xamlServiceProvider6.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(131, 41)));
			DynamicResource dynamicResource3 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension3).ProvideValue((IServiceProvider)xamlServiceProvider6);
			((IDynamicResourceHandler)boxView).SetDynamicResource(VisualElement.StyleProperty, dynamicResource3.Key);
			grid.Children.Add(boxView);
			viewCell.View = grid;
			return viewCell;
		}
	}

	public DuplicateChargesBottomSheet()
	{
		InitializeComponent();
		HideTabBar();
		HideNavBar();
	}

	public void LoadInitialDataAsync(ClarificationDetailViewModel vm)
	{
		BindingContext = vm;
	}

	private async void CloseBottomSheetButton_Tapped(object sender, EventArgs e)
	{
		await Navigation.PopAsync();
	}

	[GeneratedCode("Microsoft.Maui.Controls.SourceGen", "1.0.0.0")]
	private void InitializeComponent()
	{
		DynamicResourceExtension dynamicResourceExtension = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension2 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension3 = new DynamicResourceExtension();
		Label label = new Label();
		string value = "\uf057";
		DynamicResourceExtension dynamicResourceExtension4 = new DynamicResourceExtension();
		TapGestureRecognizer tapGestureRecognizer = new TapGestureRecognizer();
		Label label2 = new Label();
		Grid grid = new Grid();
		DynamicResourceExtension dynamicResourceExtension5 = new DynamicResourceExtension();
		BoxView boxView = new BoxView();
		DynamicResourceExtension dynamicResourceExtension6 = new DynamicResourceExtension();
		DynamicResourceExtension dynamicResourceExtension7 = new DynamicResourceExtension();
		BindingExtension bindingExtension = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension8 = new DynamicResourceExtension();
		DataTemplate dataTemplate = new DataTemplate();
		ListView listView = new ListView();
		StackLayout stackLayout = new StackLayout();
		Grid grid2 = new Grid();
		Grid grid3 = new Grid();
		DuplicateChargesBottomSheet duplicateChargesBottomSheet;
		NameScope nameScope = (NameScope)(NameScope.GetNameScope(duplicateChargesBottomSheet = this) ?? new NameScope());
		NameScope.SetNameScope(duplicateChargesBottomSheet, nameScope);
		grid3.transientNamescope = nameScope;
		grid.transientNamescope = nameScope;
		label.transientNamescope = nameScope;
		label2.transientNamescope = nameScope;
		tapGestureRecognizer.transientNamescope = nameScope;
		boxView.transientNamescope = nameScope;
		grid2.transientNamescope = nameScope;
		stackLayout.transientNamescope = nameScope;
		listView.transientNamescope = nameScope;
		grid3.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star)));
		dynamicResourceExtension.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider = new XamlServiceProvider();
		xamlServiceProvider.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(13, 40)));
		DynamicResource dynamicResource = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension).ProvideValue((IServiceProvider)xamlServiceProvider);
		((IDynamicResourceHandler)grid3).SetDynamicResource(VisualElement.BackgroundProperty, dynamicResource.Key);
		grid.SetValue(Grid.RowProperty, 0);
		grid.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Star), new ColumnDefinition(GridLength.Auto)));
		grid.SetValue(View.MarginProperty, new Thickness(0.0));
		label.SetValue(Grid.ColumnProperty, 0);
		dynamicResourceExtension2.Key = "LBTSDC";
		XamlServiceProvider xamlServiceProvider2 = new XamlServiceProvider();
		xamlServiceProvider2.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(22, 17)));
		DynamicResource dynamicResource2 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension2).ProvideValue((IServiceProvider)xamlServiceProvider2);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextProperty, dynamicResource2.Key);
		label.SetValue(Label.FontSizeProperty, 20.0);
		label.SetValue(View.MarginProperty, new Thickness(20.0));
		dynamicResourceExtension3.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider3 = new XamlServiceProvider();
		xamlServiceProvider3.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(25, 17)));
		DynamicResource dynamicResource3 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension3).ProvideValue((IServiceProvider)xamlServiceProvider3);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextColorProperty, dynamicResource3.Key);
		label.SetValue(VisualElement.BackgroundProperty, Brush.Transparent);
		label.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Start);
		label.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		label.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label.SetValue(Label.FontAutoScalingEnabledProperty, false);
		grid.Children.Add(label);
		label2.SetValue(Grid.ColumnProperty, 2);
		label2.SetValue(Label.TextProperty, value);
		label2.SetValue(Label.FontFamilyProperty, "FASolid");
		label2.SetValue(Label.FontSizeProperty, 20.0);
		label2.SetValue(View.HorizontalOptionsProperty, LayoutOptions.End);
		label2.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		dynamicResourceExtension4.Key = "Default70";
		XamlServiceProvider xamlServiceProvider4 = new XamlServiceProvider();
		xamlServiceProvider4.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(39, 17)));
		DynamicResource dynamicResource4 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension4).ProvideValue((IServiceProvider)xamlServiceProvider4);
		((IDynamicResourceHandler)label2).SetDynamicResource(Label.TextColorProperty, dynamicResource4.Key);
		label2.SetValue(View.MarginProperty, new Thickness(0.0));
		label2.SetValue(Label.PaddingProperty, new Thickness(20.0));
		label2.SetValue(VisualElement.BackgroundProperty, Brush.Transparent);
		label2.SetValue(Element.AutomationIdProperty, "LblCloseBtmSheet-DuplicateCharge");
		tapGestureRecognizer.Tapped += duplicateChargesBottomSheet.CloseBottomSheetButton_Tapped;
		label2.GestureRecognizers.Add(tapGestureRecognizer);
		grid.Children.Add(label2);
		grid3.Children.Add(grid);
		boxView.SetValue(Grid.RowProperty, 1);
		boxView.SetValue(VisualElement.IsVisibleProperty, new VisibilityConverter().ConvertFromInvariantString("False"));
		boxView.SetValue(View.MarginProperty, new Thickness(20.0, 0.0, 20.0, 20.0));
		dynamicResourceExtension5.Key = "LineHeaderStyle";
		XamlServiceProvider xamlServiceProvider5 = new XamlServiceProvider();
		xamlServiceProvider5.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(53, 13)));
		DynamicResource dynamicResource5 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension5).ProvideValue((IServiceProvider)xamlServiceProvider5);
		((IDynamicResourceHandler)boxView).SetDynamicResource(VisualElement.StyleProperty, dynamicResource5.Key);
		grid3.Children.Add(boxView);
		grid2.SetValue(Grid.RowProperty, 2);
		grid2.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Star), new RowDefinition(GridLength.Auto)));
		grid2.SetValue(View.MarginProperty, new Thickness(20.0, 0.0));
		dynamicResourceExtension6.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider6 = new XamlServiceProvider();
		xamlServiceProvider6.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(58, 17)));
		DynamicResource dynamicResource6 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension6).ProvideValue((IServiceProvider)xamlServiceProvider6);
		((IDynamicResourceHandler)grid2).SetDynamicResource(VisualElement.BackgroundProperty, dynamicResource6.Key);
		stackLayout.SetValue(Grid.RowProperty, 0);
		stackLayout.SetValue(StackLayout.OrientationProperty, StackOrientation.Vertical);
		dynamicResourceExtension7.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider7 = new XamlServiceProvider();
		xamlServiceProvider7.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(62, 17)));
		DynamicResource dynamicResource7 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension7).ProvideValue((IServiceProvider)xamlServiceProvider7);
		((IDynamicResourceHandler)stackLayout).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource7.Key);
		bindingExtension.Path = "DuplicateCharges";
		bindingExtension.TypedBinding = new TypedBinding<ClarificationDetailViewModel, ObservableCollection<DuplicateMovement>>((ClarificationDetailViewModel P_0) => (P_0 != null) ? (P_0.DuplicateCharges, true) : default((ObservableCollection<DuplicateMovement>, bool)), (ClarificationDetailViewModel P_0, ObservableCollection<DuplicateMovement> P_1) =>
		{
			if (P_0 != null)
			{
				P_0.DuplicateCharges = P_1;
			}
		}, new Tuple<Func<ClarificationDetailViewModel, object>, string>[1]
		{
			new Tuple<Func<ClarificationDetailViewModel, object>, string>((ClarificationDetailViewModel P_0) => P_0, "DuplicateCharges")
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
		listView.SetBinding(ItemsView<Cell>.ItemsSourceProperty, typedBinding);
		listView.SetValue(ListView.IsGroupingEnabledProperty, false);
		listView.SetValue(ListView.HasUnevenRowsProperty, true);
		listView.SetValue(ListView.SeparatorVisibilityProperty, SeparatorVisibility.None);
		listView.SetValue(ListView.SelectionModeProperty, ListViewSelectionMode.None);
		dynamicResourceExtension8.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider8 = new XamlServiceProvider();
		xamlServiceProvider8.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(69, 21)));
		DynamicResource dynamicResource8 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension8).ProvideValue((IServiceProvider)xamlServiceProvider8);
		((IDynamicResourceHandler)listView).SetDynamicResource(VisualElement.BackgroundProperty, dynamicResource8.Key);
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
		object[] array = new object[0 + 6];
		array[0] = dataTemplate;
		array[1] = listView;
		array[2] = stackLayout;
		array[3] = grid2;
		array[4] = grid3;
		array[5] = duplicateChargesBottomSheet;
		object[] parentValues = array;
		DuplicateChargesBottomSheet root = duplicateChargesBottomSheet;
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
			DynamicResourceExtension dynamicResourceExtension9 = new DynamicResourceExtension();
			RowDefinition rowDefinition = new RowDefinition();
			RowDefinition rowDefinition2 = new RowDefinition();
			RowDefinition rowDefinition3 = new RowDefinition();
			ColumnDefinition columnDefinition = new ColumnDefinition();
			ColumnDefinition columnDefinition2 = new ColumnDefinition();
			ColumnDefinition columnDefinition3 = new ColumnDefinition();
			BindingExtension bindingExtension2 = new BindingExtension();
			BindingExtension bindingExtension3 = new BindingExtension();
			TapGestureRecognizer tapGestureRecognizer2 = new TapGestureRecognizer();
			BindingExtension bindingExtension4 = new BindingExtension();
			CustomRadioButton customRadioButton = new CustomRadioButton();
			BindingExtension bindingExtension5 = new BindingExtension();
			DynamicResourceExtension dynamicResourceExtension10 = new DynamicResourceExtension();
			BindingExtension bindingExtension6 = new BindingExtension();
			Setter setter = new Setter();
			DataTrigger dataTrigger = new DataTrigger(typeof(Label));
			Label label3 = new Label();
			BindingExtension bindingExtension7 = new BindingExtension();
			BindingExtension bindingExtension8 = new BindingExtension();
			BindingExtension bindingExtension9 = new BindingExtension();
			BalanceLabel balanceLabel = new BalanceLabel();
			DynamicResourceExtension dynamicResourceExtension11 = new DynamicResourceExtension();
			BoxView boxView2 = new BoxView();
			Grid grid4 = new Grid();
			ViewCell viewCell = new ViewCell();
			NameScope value2 = new NameScope();
			NameScope.SetNameScope(viewCell, value2);
			grid4.transientNamescope = value2;
			tapGestureRecognizer2.transientNamescope = value2;
			customRadioButton.transientNamescope = value2;
			label3.transientNamescope = value2;
			balanceLabel.transientNamescope = value2;
			boxView2.transientNamescope = value2;
			grid4.SetValue(Microsoft.Maui.Controls.Layout.PaddingProperty, new Thickness(10.0));
			dynamicResourceExtension9.Key = "BgFrameContent";
			XamlServiceProvider xamlServiceProvider9 = new XamlServiceProvider();
			xamlServiceProvider9.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(76, 37)));
			DynamicResource dynamicResource9 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension9).ProvideValue((IServiceProvider)xamlServiceProvider9);
			((IDynamicResourceHandler)grid4).SetDynamicResource(VisualElement.BackgroundProperty, dynamicResource9.Key);
			rowDefinition.SetValue(RowDefinition.HeightProperty, GridLength.Auto);
			((DefinitionCollection<RowDefinition>)grid4.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition);
			rowDefinition2.SetValue(RowDefinition.HeightProperty, GridLength.Auto);
			((DefinitionCollection<RowDefinition>)grid4.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition2);
			rowDefinition3.SetValue(RowDefinition.HeightProperty, GridLength.Auto);
			((DefinitionCollection<RowDefinition>)grid4.GetValue(Grid.RowDefinitionsProperty)).Add(rowDefinition3);
			columnDefinition.SetValue(ColumnDefinition.WidthProperty, GridLength.Auto);
			((DefinitionCollection<ColumnDefinition>)grid4.GetValue(Grid.ColumnDefinitionsProperty)).Add(columnDefinition);
			columnDefinition2.SetValue(ColumnDefinition.WidthProperty, GridLength.Star);
			((DefinitionCollection<ColumnDefinition>)grid4.GetValue(Grid.ColumnDefinitionsProperty)).Add(columnDefinition2);
			columnDefinition3.SetValue(ColumnDefinition.WidthProperty, GridLength.Auto);
			((DefinitionCollection<ColumnDefinition>)grid4.GetValue(Grid.ColumnDefinitionsProperty)).Add(columnDefinition3);
			tapGestureRecognizer2.SetValue(TapGestureRecognizer.NumberOfTapsRequiredProperty, 1);
			bindingExtension2.Path = "DuplicateMovementCommand";
			bindingExtension2.TypedBinding = new TypedBinding<DuplicateMovement, ICommand>((DuplicateMovement P_0) => (P_0 != null) ? (P_0.DuplicateMovementCommand, true) : default((ICommand, bool)), (DuplicateMovement P_0, ICommand P_1) =>
			{
				if (P_0 != null)
				{
					P_0.DuplicateMovementCommand = P_1;
				}
			}, new Tuple<Func<DuplicateMovement, object>, string>[1]
			{
				new Tuple<Func<DuplicateMovement, object>, string>((DuplicateMovement P_0) => P_0, "DuplicateMovementCommand")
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
			tapGestureRecognizer2.SetBinding(TapGestureRecognizer.CommandProperty, typedBinding2);
			bindingExtension3.Path = ".";
			bindingExtension3.TypedBinding = new TypedBinding<DuplicateMovement, DuplicateMovement>((DuplicateMovement P_0) => (P_0, true), null, null);
			bindingExtension3.TypedBinding.Mode = bindingExtension3.Mode;
			bindingExtension3.TypedBinding.Converter = bindingExtension3.Converter;
			bindingExtension3.TypedBinding.ConverterParameter = bindingExtension3.ConverterParameter;
			bindingExtension3.TypedBinding.StringFormat = bindingExtension3.StringFormat;
			bindingExtension3.TypedBinding.Source = bindingExtension3.Source;
			bindingExtension3.TypedBinding.UpdateSourceEventName = bindingExtension3.UpdateSourceEventName;
			bindingExtension3.TypedBinding.FallbackValue = bindingExtension3.FallbackValue;
			bindingExtension3.TypedBinding.TargetNullValue = bindingExtension3.TargetNullValue;
			BindingBase typedBinding3 = bindingExtension3.TypedBinding;
			tapGestureRecognizer2.SetBinding(TapGestureRecognizer.CommandParameterProperty, typedBinding3);
			grid4.GestureRecognizers.Add(tapGestureRecognizer2);
			customRadioButton.SetValue(VisualElement.IsVisibleProperty, new VisibilityConverter().ConvertFromInvariantString("False"));
			customRadioButton.SetValue(Grid.RowProperty, 0);
			customRadioButton.SetValue(TemplatedView.PaddingProperty, new Thickness(0.0, 0.0));
			customRadioButton.SetValue(Grid.ColumnProperty, 0);
			bindingExtension4.Path = "IsSelected";
			bindingExtension4.TypedBinding = new TypedBinding<DuplicateMovement, bool>((DuplicateMovement P_0) => (P_0 != null) ? (P_0.IsSelected, true) : default((bool, bool)), (DuplicateMovement P_0, bool P_1) =>
			{
				if (P_0 != null)
				{
					P_0.IsSelected = P_1;
				}
			}, new Tuple<Func<DuplicateMovement, object>, string>[1]
			{
				new Tuple<Func<DuplicateMovement, object>, string>((DuplicateMovement P_0) => P_0, "IsSelected")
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
			customRadioButton.SetBinding(RadioButton.IsCheckedProperty, typedBinding4);
			customRadioButton.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
			grid4.Children.Add(customRadioButton);
			label3.SetValue(Grid.RowProperty, 0);
			label3.SetValue(Grid.RowSpanProperty, 2);
			label3.SetValue(Grid.ColumnProperty, 1);
			label3.SetValue(View.MarginProperty, new Thickness(0.0));
			bindingExtension5.Path = "Movement.Description";
			bindingExtension5.TypedBinding = new TypedBinding<DuplicateMovement, string>((DuplicateMovement P_0) =>
			{
				object obj = P_0;
				if (obj != null)
				{
					obj = ((DuplicateMovement)obj).Movement;
					if (obj != null)
					{
						return (((Movement)obj).Description, true);
					}
				}
				return ((string, bool))default;
			}, (DuplicateMovement P_0, string P_1) =>
			{
				object obj = P_0;
				if (obj != null)
				{
					obj = ((DuplicateMovement)obj).Movement;
					if (obj != null)
					{
						((Movement)obj).Description = P_1;
					}
				}
			}, new Tuple<Func<DuplicateMovement, object>, string>[2]
			{
				new Tuple<Func<DuplicateMovement, object>, string>((DuplicateMovement P_0) => P_0, "Movement"),
				new Tuple<Func<DuplicateMovement, object>, string>((DuplicateMovement P_0) => P_0.Movement, "Description")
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
			dynamicResourceExtension10.Key = "Default80";
			XamlServiceProvider xamlServiceProvider10 = new XamlServiceProvider();
			xamlServiceProvider10.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(101, 41)));
			DynamicResource dynamicResource10 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension10).ProvideValue((IServiceProvider)xamlServiceProvider10);
			((IDynamicResourceHandler)label3).SetDynamicResource(Label.TextColorProperty, dynamicResource10.Key);
			label3.SetValue(Label.FontSizeProperty, 14.0);
			label3.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
			label3.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Start);
			label3.SetValue(Label.HorizontalTextAlignmentProperty, TextAlignment.Start);
			label3.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
			label3.SetValue(Label.VerticalTextAlignmentProperty, TextAlignment.Center);
			bindingExtension6.Path = "IsItalic";
			XamlServiceProvider xamlServiceProvider11 = new XamlServiceProvider();
			Type? typeFromHandle = typeof(IXamlTypeResolver);
			XmlNamespaceResolver xmlNamespaceResolver = new XmlNamespaceResolver();
			xmlNamespaceResolver.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
			xmlNamespaceResolver.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
			xmlNamespaceResolver.Add("local", "clr-namespace:Colibri.App.Features");
			xmlNamespaceResolver.Add("vm", "clr-namespace:Colibri.App.ViewModels.Movements.Clarifications");
			xmlNamespaceResolver.Add("vmm", "clr-namespace:Colibri.App.Models.Home");
			xmlNamespaceResolver.Add("icons", "clr-namespace:Colibri.App.Models");
			xmlNamespaceResolver.Add("lblControls", "clr-namespace:Colibri.App.Controls.Label");
			xmlNamespaceResolver.Add("rbControls", "clr-namespace:Colibri.App.Controls.RadioButton");
			xamlServiceProvider11.Add(typeFromHandle, new XamlTypeResolver(xmlNamespaceResolver, typeof(_003CInitializeComponent_003E_anonXamlCDataTemplate_12).Assembly));
			BindingBase binding = ((IMarkupExtension<BindingBase>)bindingExtension6).ProvideValue((IServiceProvider)xamlServiceProvider11);
			dataTrigger.Binding = binding;
			dataTrigger.Value = "True";
			setter.Property = Label.FontAttributesProperty;
			setter.Value = "Italic";
			setter.Value = FontAttributes.Italic;
			dataTrigger.Setters.Add(setter);
			((ICollection<TriggerBase>)label3.GetValue(VisualElement.TriggersProperty)).Add((TriggerBase)dataTrigger);
			grid4.Children.Add(label3);
			balanceLabel.SetValue(Grid.RowProperty, 0);
			balanceLabel.SetValue(Grid.RowSpanProperty, 2);
			balanceLabel.SetValue(Grid.ColumnProperty, 2);
			balanceLabel.SetValue(View.MarginProperty, new Thickness(0.0));
			balanceLabel.SetValue(BalanceLabel.DefaultFontProperty, true);
			bindingExtension7.Path = "Movement.Balance";
			bindingExtension7.TypedBinding = new TypedBinding<DuplicateMovement, decimal>((DuplicateMovement P_0) =>
			{
				object obj = P_0;
				if (obj != null)
				{
					obj = ((DuplicateMovement)obj).Movement;
					if (obj != null)
					{
						return (((Movement)obj).Balance, true);
					}
				}
				return ((decimal, bool))default;
			}, (DuplicateMovement P_0, decimal P_1) =>
			{
				object obj = P_0;
				if (obj != null)
				{
					obj = ((DuplicateMovement)obj).Movement;
					if (obj != null)
					{
						((Movement)obj).Balance = P_1;
					}
				}
			}, new Tuple<Func<DuplicateMovement, object>, string>[2]
			{
				new Tuple<Func<DuplicateMovement, object>, string>((DuplicateMovement P_0) => P_0, "Movement"),
				new Tuple<Func<DuplicateMovement, object>, string>((DuplicateMovement P_0) => P_0.Movement, "Balance")
			});
			bindingExtension7.TypedBinding.Mode = bindingExtension7.Mode;
			bindingExtension7.TypedBinding.Converter = bindingExtension7.Converter;
			bindingExtension7.TypedBinding.ConverterParameter = bindingExtension7.ConverterParameter;
			bindingExtension7.TypedBinding.StringFormat = bindingExtension7.StringFormat;
			bindingExtension7.TypedBinding.Source = bindingExtension7.Source;
			bindingExtension7.TypedBinding.UpdateSourceEventName = bindingExtension7.UpdateSourceEventName;
			bindingExtension7.TypedBinding.FallbackValue = bindingExtension7.FallbackValue;
			bindingExtension7.TypedBinding.TargetNullValue = bindingExtension7.TargetNullValue;
			BindingBase typedBinding6 = bindingExtension7.TypedBinding;
			balanceLabel.SetBinding(BalanceLabel.BalanceValueProperty, typedBinding6);
			bindingExtension8.Path = "MovementType";
			XamlServiceProvider xamlServiceProvider12 = new XamlServiceProvider();
			Type? typeFromHandle2 = typeof(IXamlTypeResolver);
			XmlNamespaceResolver xmlNamespaceResolver2 = new XmlNamespaceResolver();
			xmlNamespaceResolver2.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
			xmlNamespaceResolver2.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
			xmlNamespaceResolver2.Add("local", "clr-namespace:Colibri.App.Features");
			xmlNamespaceResolver2.Add("vm", "clr-namespace:Colibri.App.ViewModels.Movements.Clarifications");
			xmlNamespaceResolver2.Add("vmm", "clr-namespace:Colibri.App.Models.Home");
			xmlNamespaceResolver2.Add("icons", "clr-namespace:Colibri.App.Models");
			xmlNamespaceResolver2.Add("lblControls", "clr-namespace:Colibri.App.Controls.Label");
			xmlNamespaceResolver2.Add("rbControls", "clr-namespace:Colibri.App.Controls.RadioButton");
			xamlServiceProvider12.Add(typeFromHandle2, new XamlTypeResolver(xmlNamespaceResolver2, typeof(_003CInitializeComponent_003E_anonXamlCDataTemplate_12).Assembly));
			BindingBase binding2 = ((IMarkupExtension<BindingBase>)bindingExtension8).ProvideValue((IServiceProvider)xamlServiceProvider12);
			balanceLabel.SetBinding(BalanceLabel.IsExitProperty, binding2);
			bindingExtension9.Path = "Status";
			XamlServiceProvider xamlServiceProvider13 = new XamlServiceProvider();
			Type? typeFromHandle3 = typeof(IXamlTypeResolver);
			XmlNamespaceResolver xmlNamespaceResolver3 = new XmlNamespaceResolver();
			xmlNamespaceResolver3.Add("", "http://schemas.microsoft.com/dotnet/2021/maui");
			xmlNamespaceResolver3.Add("x", "http://schemas.microsoft.com/winfx/2009/xaml");
			xmlNamespaceResolver3.Add("local", "clr-namespace:Colibri.App.Features");
			xmlNamespaceResolver3.Add("vm", "clr-namespace:Colibri.App.ViewModels.Movements.Clarifications");
			xmlNamespaceResolver3.Add("vmm", "clr-namespace:Colibri.App.Models.Home");
			xmlNamespaceResolver3.Add("icons", "clr-namespace:Colibri.App.Models");
			xmlNamespaceResolver3.Add("lblControls", "clr-namespace:Colibri.App.Controls.Label");
			xmlNamespaceResolver3.Add("rbControls", "clr-namespace:Colibri.App.Controls.RadioButton");
			xamlServiceProvider13.Add(typeFromHandle3, new XamlTypeResolver(xmlNamespaceResolver3, typeof(_003CInitializeComponent_003E_anonXamlCDataTemplate_12).Assembly));
			BindingBase binding3 = ((IMarkupExtension<BindingBase>)bindingExtension9).ProvideValue((IServiceProvider)xamlServiceProvider13);
			balanceLabel.SetBinding(BalanceLabel.StatusBalanceProperty, binding3);
			balanceLabel.SetValue(View.HorizontalOptionsProperty, LayoutOptions.End);
			balanceLabel.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
			grid4.Children.Add(balanceLabel);
			boxView2.SetValue(Grid.RowProperty, 3);
			boxView2.SetValue(Grid.ColumnSpanProperty, 3);
			boxView2.SetValue(View.MarginProperty, new Thickness(0.0, 10.0));
			dynamicResourceExtension11.Key = "LineStyle";
			XamlServiceProvider xamlServiceProvider14 = new XamlServiceProvider();
			xamlServiceProvider14.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(131, 41)));
			DynamicResource dynamicResource11 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension11).ProvideValue((IServiceProvider)xamlServiceProvider14);
			((IDynamicResourceHandler)boxView2).SetDynamicResource(VisualElement.StyleProperty, dynamicResource11.Key);
			grid4.Children.Add(boxView2);
			viewCell.View = grid4;
			return viewCell;
		};
		listView.SetValue(ItemsView<Cell>.ItemTemplateProperty, dataTemplate);
		stackLayout.Children.Add(listView);
		grid2.Children.Add(stackLayout);
		grid3.Children.Add(grid2);
		duplicateChargesBottomSheet.SetValue(ContentPage.ContentProperty, grid3);
	}
}
