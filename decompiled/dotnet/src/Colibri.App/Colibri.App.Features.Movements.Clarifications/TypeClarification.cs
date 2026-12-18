using System;
using System.CodeDom.Compiler;
using System.Collections.Generic;
using System.Collections.ObjectModel;
using System.Threading.Tasks;
using System.Windows.Input;
using Colibri.App.Models.Controls;
using Colibri.App.Models.Home;
using Colibri.App.ViewModels.Movements.Clarifications;
using Microsoft.Maui;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Controls.Internals;
using Microsoft.Maui.Controls.Xaml;
using Microsoft.Maui.Controls.Xaml.Internals;

namespace Colibri.App.Features.Movements.Clarifications;

[XamlFilePath("Features/Movements/Clarifications/TypeClarification.xaml")]
public class TypeClarification : BasePage
{
	private readonly TypeClarificationViewModel _vm;

	public TypeClarification(TypeClarificationViewModel vm)
	{
		InitializeComponent();
		HideTabBar();
		HideNavBar();
		_vm = vm;
		BindingContext = _vm;
	}

	public void LoadInitialData(Movement movement, Account account, List<Movement> movements = null)
	{
		_vm.LoadInitialData(movement, account, movements);
	}

	private async void ClosePopUp_Tapped(object sender, EventArgs e)
	{
		await ClosePopUpAsync();
	}

	private async Task ClosePopUpAsync()
	{
		await Navigation.PopAsync();
	}

	private void OnRadioButtonCheckedChanged(object sender, CheckedChangedEventArgs e)
	{
		if (e.Value && sender is RadioButton { Value: var value } && int.TryParse(value?.ToString(), out var result))
		{
			_vm.SelectedClarificationType = result;
		}
	}

	protected override bool OnBackButtonPressed()
	{
		return true;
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
		BindingExtension bindingExtension = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension6 = new DynamicResourceExtension();
		DataTemplate dataTemplate = new DataTemplate();
		DataTemplate dataTemplate2 = new DataTemplate();
		CollectionView collectionView = new CollectionView();
		VerticalStackLayout verticalStackLayout = new VerticalStackLayout();
		ScrollView scrollView = new ScrollView();
		Grid grid2 = new Grid();
		DynamicResourceExtension dynamicResourceExtension7 = new DynamicResourceExtension();
		BindingExtension bindingExtension2 = new BindingExtension();
		DynamicResourceExtension dynamicResourceExtension8 = new DynamicResourceExtension();
		Button button = new Button();
		StackLayout stackLayout = new StackLayout();
		Grid grid3 = new Grid();
		TypeClarification typeClarification;
		NameScope nameScope = (NameScope)(NameScope.GetNameScope(typeClarification = this) ?? new NameScope());
		NameScope.SetNameScope(typeClarification, nameScope);
		grid3.transientNamescope = nameScope;
		grid.transientNamescope = nameScope;
		label.transientNamescope = nameScope;
		label2.transientNamescope = nameScope;
		tapGestureRecognizer.transientNamescope = nameScope;
		boxView.transientNamescope = nameScope;
		grid2.transientNamescope = nameScope;
		scrollView.transientNamescope = nameScope;
		verticalStackLayout.transientNamescope = nameScope;
		collectionView.transientNamescope = nameScope;
		stackLayout.transientNamescope = nameScope;
		button.transientNamescope = nameScope;
		grid3.SetValue(View.MarginProperty, new Thickness(0.0));
		grid3.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Auto), new RowDefinition(GridLength.Star), new RowDefinition(GridLength.Auto)));
		dynamicResourceExtension.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider = new XamlServiceProvider();
		xamlServiceProvider.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(15, 17)));
		DynamicResource dynamicResource = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension).ProvideValue((IServiceProvider)xamlServiceProvider);
		((IDynamicResourceHandler)grid3).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource.Key);
		grid.SetValue(Grid.RowProperty, 0);
		grid.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Star), new ColumnDefinition(GridLength.Auto)));
		grid.SetValue(View.MarginProperty, new Thickness(0.0));
		label.SetValue(Grid.ColumnProperty, 0);
		dynamicResourceExtension2.Key = "LBTDTC";
		XamlServiceProvider xamlServiceProvider2 = new XamlServiceProvider();
		xamlServiceProvider2.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(22, 25)));
		DynamicResource dynamicResource2 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension2).ProvideValue((IServiceProvider)xamlServiceProvider2);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextProperty, dynamicResource2.Key);
		label.SetValue(Label.FontSizeProperty, 20.0);
		label.SetValue(View.MarginProperty, new Thickness(20.0));
		dynamicResourceExtension3.Key = "TxtContrast";
		XamlServiceProvider xamlServiceProvider3 = new XamlServiceProvider();
		xamlServiceProvider3.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(25, 25)));
		DynamicResource dynamicResource3 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension3).ProvideValue((IServiceProvider)xamlServiceProvider3);
		((IDynamicResourceHandler)label).SetDynamicResource(Label.TextColorProperty, dynamicResource3.Key);
		label.SetValue(VisualElement.BackgroundProperty, Brush.Transparent);
		label.SetValue(View.HorizontalOptionsProperty, LayoutOptions.Start);
		label.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		label.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
		label.SetValue(Label.FontAutoScalingEnabledProperty, false);
		grid.Children.Add(label);
		label2.SetValue(Grid.ColumnProperty, 1);
		label2.SetValue(Label.TextProperty, value);
		label2.SetValue(Label.FontFamilyProperty, "FASolid");
		label2.SetValue(Label.FontSizeProperty, 20.0);
		label2.SetValue(View.HorizontalOptionsProperty, LayoutOptions.End);
		label2.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
		dynamicResourceExtension4.Key = "Default70";
		XamlServiceProvider xamlServiceProvider4 = new XamlServiceProvider();
		xamlServiceProvider4.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(37, 25)));
		DynamicResource dynamicResource4 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension4).ProvideValue((IServiceProvider)xamlServiceProvider4);
		((IDynamicResourceHandler)label2).SetDynamicResource(Label.TextColorProperty, dynamicResource4.Key);
		label2.SetValue(View.MarginProperty, new Thickness(0.0));
		label2.SetValue(Label.PaddingProperty, new Thickness(20.0));
		label2.SetValue(VisualElement.BackgroundProperty, Brush.Transparent);
		label2.SetValue(Element.AutomationIdProperty, "LblClosePopUp-TypeClarification");
		tapGestureRecognizer.Tapped += typeClarification.ClosePopUp_Tapped;
		label2.GestureRecognizers.Add(tapGestureRecognizer);
		grid.Children.Add(label2);
		grid3.Children.Add(grid);
		boxView.SetValue(View.MarginProperty, new Thickness(20.0, 60.0, 20.0, 20.0));
		dynamicResourceExtension5.Key = "LineStyle";
		XamlServiceProvider xamlServiceProvider5 = new XamlServiceProvider();
		xamlServiceProvider5.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(50, 21)));
		DynamicResource dynamicResource5 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension5).ProvideValue((IServiceProvider)xamlServiceProvider5);
		((IDynamicResourceHandler)boxView).SetDynamicResource(VisualElement.StyleProperty, dynamicResource5.Key);
		grid3.Children.Add(boxView);
		grid2.SetValue(Grid.RowProperty, 2);
		grid2.SetValue(View.MarginProperty, new Thickness(20.0, 0.0));
		verticalStackLayout.SetValue(StackBase.SpacingProperty, 15.0);
		collectionView.SetValue(View.MarginProperty, new Thickness(0.0, 0.0, 0.0, 0.0));
		bindingExtension.Path = "Actions";
		bindingExtension.TypedBinding = new TypedBinding<TypeClarificationViewModel, ObservableCollection<MovementActionsGroup>>((TypeClarificationViewModel P_0) => (P_0 != null) ? (P_0.Actions, true) : default((ObservableCollection<MovementActionsGroup>, bool)), (TypeClarificationViewModel P_0, ObservableCollection<MovementActionsGroup> P_1) =>
		{
			if (P_0 != null)
			{
				P_0.Actions = P_1;
			}
		}, new Tuple<Func<TypeClarificationViewModel, object>, string>[1]
		{
			new Tuple<Func<TypeClarificationViewModel, object>, string>((TypeClarificationViewModel P_0) => P_0, "Actions")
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
		collectionView.SetBinding(ItemsView.ItemsSourceProperty, typedBinding);
		collectionView.SetValue(GroupableItemsView.IsGroupedProperty, true);
		collectionView.SetValue(SelectableItemsView.SelectionModeProperty, SelectionMode.None);
		dynamicResourceExtension6.Key = "BgFrameContent";
		XamlServiceProvider xamlServiceProvider6 = new XamlServiceProvider();
		xamlServiceProvider6.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(62, 33)));
		DynamicResource dynamicResource6 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension6).ProvideValue((IServiceProvider)xamlServiceProvider6);
		((IDynamicResourceHandler)collectionView).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource6.Key);
		collectionView.SetValue(ItemsView.VerticalScrollBarVisibilityProperty, ScrollBarVisibility.Never);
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
		object[] array = new object[0 + 7];
		array[0] = dataTemplate;
		array[1] = collectionView;
		array[2] = verticalStackLayout;
		array[3] = scrollView;
		array[4] = grid2;
		array[5] = grid3;
		array[6] = typeClarification;
		object[] parentValues = array;
		TypeClarification root = typeClarification;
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
			DynamicResourceExtension dynamicResourceExtension9 = new DynamicResourceExtension();
			BindingExtension bindingExtension3 = new BindingExtension();
			DynamicResourceExtension dynamicResourceExtension10 = new DynamicResourceExtension();
			Label label3 = new Label();
			Grid grid4 = new Grid();
			NameScope value2 = new NameScope();
			NameScope.SetNameScope(grid4, value2);
			label3.transientNamescope = value2;
			grid4.SetValue(Microsoft.Maui.Controls.Layout.PaddingProperty, new Thickness(0.0));
			dynamicResourceExtension9.Key = "BgFrameContent";
			XamlServiceProvider xamlServiceProvider9 = new XamlServiceProvider();
			xamlServiceProvider9.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(67, 45)));
			DynamicResource dynamicResource9 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension9).ProvideValue((IServiceProvider)xamlServiceProvider9);
			((IDynamicResourceHandler)grid4).SetDynamicResource(VisualElement.BackgroundColorProperty, dynamicResource9.Key);
			bindingExtension3.Path = "Key";
			bindingExtension3.TypedBinding = new TypedBinding<MovementActionsGroup, string>((MovementActionsGroup P_0) => (P_0 != null) ? (P_0.Key, true) : default((string, bool)), (MovementActionsGroup P_0, string P_1) =>
			{
				if (P_0 != null)
				{
					P_0.Key = P_1;
				}
			}, new Tuple<Func<MovementActionsGroup, object>, string>[1]
			{
				new Tuple<Func<MovementActionsGroup, object>, string>((MovementActionsGroup P_0) => P_0, "Key")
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
			label3.SetBinding(Label.TextProperty, typedBinding3);
			label3.SetValue(Label.FontSizeProperty, 18.0);
			label3.SetValue(Label.FontAttributesProperty, FontAttributes.Bold);
			dynamicResourceExtension10.Key = "Default80";
			XamlServiceProvider xamlServiceProvider10 = new XamlServiceProvider();
			xamlServiceProvider10.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(72, 49)));
			DynamicResource dynamicResource10 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension10).ProvideValue((IServiceProvider)xamlServiceProvider10);
			((IDynamicResourceHandler)label3).SetDynamicResource(Label.TextColorProperty, dynamicResource10.Key);
			grid4.Children.Add(label3);
			return grid4;
		};
		collectionView.SetValue(GroupableItemsView.GroupHeaderTemplateProperty, dataTemplate);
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
		NameScope _scope149 = nameScope;
		object[] array2 = new object[0 + 7];
		array2[0] = dataTemplate2;
		array2[1] = collectionView;
		array2[2] = verticalStackLayout;
		array2[3] = scrollView;
		array2[4] = grid2;
		array2[5] = grid3;
		array2[6] = typeClarification;
		object[] parentValues2 = array2;
		TypeClarification root2 = typeClarification;
		dataTemplate2.LoadTemplate = () =>
		{
			NameScope nameScope2 = _scope75;
			NameScope nameScope3 = _scope76;
			NameScope nameScope4 = _scope77;
			NameScope nameScope5 = _scope78;
			NameScope nameScope6 = _scope79;
			NameScope nameScope7 = _scope80;
			NameScope nameScope8 = _scope81;
			NameScope nameScope9 = _scope82;
			NameScope nameScope10 = _scope83;
			NameScope nameScope11 = _scope84;
			NameScope nameScope12 = _scope85;
			NameScope nameScope13 = _scope86;
			NameScope nameScope14 = _scope87;
			NameScope nameScope15 = _scope88;
			NameScope nameScope16 = _scope89;
			NameScope nameScope17 = _scope90;
			NameScope nameScope18 = _scope91;
			NameScope nameScope19 = _scope92;
			NameScope nameScope20 = _scope93;
			NameScope nameScope21 = _scope94;
			NameScope nameScope22 = _scope95;
			NameScope nameScope23 = _scope96;
			NameScope nameScope24 = _scope97;
			NameScope nameScope25 = _scope98;
			NameScope nameScope26 = _scope99;
			NameScope nameScope27 = _scope100;
			NameScope nameScope28 = _scope101;
			NameScope nameScope29 = _scope102;
			NameScope nameScope30 = _scope103;
			NameScope nameScope31 = _scope104;
			NameScope nameScope32 = _scope105;
			NameScope nameScope33 = _scope106;
			NameScope nameScope34 = _scope107;
			NameScope nameScope35 = _scope108;
			NameScope nameScope36 = _scope109;
			NameScope nameScope37 = _scope110;
			NameScope nameScope38 = _scope111;
			NameScope nameScope39 = _scope112;
			NameScope nameScope40 = _scope113;
			NameScope nameScope41 = _scope114;
			NameScope nameScope42 = _scope115;
			NameScope nameScope43 = _scope116;
			NameScope nameScope44 = _scope117;
			NameScope nameScope45 = _scope118;
			NameScope nameScope46 = _scope119;
			NameScope nameScope47 = _scope120;
			NameScope nameScope48 = _scope121;
			NameScope nameScope49 = _scope122;
			NameScope nameScope50 = _scope123;
			NameScope nameScope51 = _scope124;
			NameScope nameScope52 = _scope125;
			NameScope nameScope53 = _scope126;
			NameScope nameScope54 = _scope127;
			NameScope nameScope55 = _scope128;
			NameScope nameScope56 = _scope129;
			NameScope nameScope57 = _scope130;
			NameScope nameScope58 = _scope131;
			NameScope nameScope59 = _scope132;
			NameScope nameScope60 = _scope133;
			NameScope nameScope61 = _scope134;
			NameScope nameScope62 = _scope135;
			NameScope nameScope63 = _scope136;
			NameScope nameScope64 = _scope137;
			NameScope nameScope65 = _scope138;
			NameScope nameScope66 = _scope139;
			NameScope nameScope67 = _scope140;
			NameScope nameScope68 = _scope141;
			NameScope nameScope69 = _scope142;
			NameScope nameScope70 = _scope143;
			NameScope nameScope71 = _scope144;
			NameScope nameScope72 = _scope145;
			NameScope nameScope73 = _scope146;
			NameScope nameScope74 = _scope147;
			NameScope nameScope75 = _scope148;
			NameScope nameScope76 = _scope149;
			BindingExtension bindingExtension3 = new BindingExtension();
			DynamicResourceExtension dynamicResourceExtension9 = new DynamicResourceExtension();
			Label label3 = new Label();
			BindingExtension bindingExtension4 = new BindingExtension();
			DynamicResourceExtension dynamicResourceExtension10 = new DynamicResourceExtension();
			Label label4 = new Label();
			VerticalStackLayout verticalStackLayout2 = new VerticalStackLayout();
			BindingExtension bindingExtension5 = new BindingExtension();
			BindingExtension bindingExtension6 = new BindingExtension();
			DynamicResourceExtension dynamicResourceExtension11 = new DynamicResourceExtension();
			RadioButton radioButton = new RadioButton();
			Grid grid4 = new Grid();
			NameScope value2 = new NameScope();
			NameScope.SetNameScope(grid4, value2);
			verticalStackLayout2.transientNamescope = value2;
			label3.transientNamescope = value2;
			label4.transientNamescope = value2;
			radioButton.transientNamescope = value2;
			grid4.SetValue(Grid.RowDefinitionsProperty, new RowDefinitionCollection(new RowDefinition(GridLength.Star)));
			grid4.SetValue(Grid.ColumnDefinitionsProperty, new ColumnDefinitionCollection(new ColumnDefinition(GridLength.Star), new ColumnDefinition(GridLength.Auto)));
			verticalStackLayout2.SetValue(Grid.ColumnProperty, 0);
			verticalStackLayout2.SetValue(Grid.RowProperty, 0);
			verticalStackLayout2.SetValue(Microsoft.Maui.Controls.Layout.PaddingProperty, new Thickness(12.0));
			verticalStackLayout2.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
			bindingExtension3.Path = "Text";
			bindingExtension3.TypedBinding = new TypedBinding<ActionItem, string>((ActionItem P_0) => (P_0 != null) ? (P_0.Text, true) : default((string, bool)), (ActionItem P_0, string P_1) =>
			{
				if (P_0 != null)
				{
					P_0.Text = P_1;
				}
			}, new Tuple<Func<ActionItem, object>, string>[1]
			{
				new Tuple<Func<ActionItem, object>, string>((ActionItem P_0) => P_0, "Text")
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
			label3.SetBinding(Label.TextProperty, typedBinding3);
			label3.SetValue(Label.FontSizeProperty, 16.0);
			label3.SetValue(Label.PaddingProperty, new Thickness(0.0, 0.0, 0.0, 10.0));
			dynamicResourceExtension9.Key = "Default80";
			XamlServiceProvider xamlServiceProvider9 = new XamlServiceProvider();
			xamlServiceProvider9.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(90, 53)));
			DynamicResource dynamicResource9 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension9).ProvideValue((IServiceProvider)xamlServiceProvider9);
			((IDynamicResourceHandler)label3).SetDynamicResource(Label.TextColorProperty, dynamicResource9.Key);
			verticalStackLayout2.Children.Add(label3);
			bindingExtension4.Path = "Detail";
			bindingExtension4.TypedBinding = new TypedBinding<ActionItem, string>((ActionItem P_0) => (P_0 != null) ? (P_0.Detail, true) : default((string, bool)), (ActionItem P_0, string P_1) =>
			{
				if (P_0 != null)
				{
					P_0.Detail = P_1;
				}
			}, new Tuple<Func<ActionItem, object>, string>[1]
			{
				new Tuple<Func<ActionItem, object>, string>((ActionItem P_0) => P_0, "Detail")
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
			label4.SetBinding(Label.TextProperty, typedBinding4);
			label4.SetValue(Label.FontSizeProperty, 12.0);
			dynamicResourceExtension10.Key = "Default60";
			XamlServiceProvider xamlServiceProvider10 = new XamlServiceProvider();
			xamlServiceProvider10.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(94, 53)));
			DynamicResource dynamicResource10 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension10).ProvideValue((IServiceProvider)xamlServiceProvider10);
			((IDynamicResourceHandler)label4).SetDynamicResource(Label.TextColorProperty, dynamicResource10.Key);
			verticalStackLayout2.Children.Add(label4);
			grid4.Children.Add(verticalStackLayout2);
			radioButton.SetValue(Grid.ColumnProperty, 2);
			radioButton.SetValue(Grid.RowProperty, 0);
			bindingExtension5.Path = "RadioBtnItem.GroupName";
			bindingExtension5.TypedBinding = new TypedBinding<ActionItem, string>((ActionItem P_0) =>
			{
				object obj = P_0;
				if (obj != null)
				{
					obj = ((ActionItem)obj).RadioBtnItem;
					if (obj != null)
					{
						return (((RadioButtonItem)obj).GroupName, true);
					}
				}
				return ((string, bool))default;
			}, (ActionItem P_0, string P_1) =>
			{
				object obj = P_0;
				if (obj != null)
				{
					obj = ((ActionItem)obj).RadioBtnItem;
					if (obj != null)
					{
						((RadioButtonItem)obj).GroupName = P_1;
					}
				}
			}, new Tuple<Func<ActionItem, object>, string>[2]
			{
				new Tuple<Func<ActionItem, object>, string>((ActionItem P_0) => P_0, "RadioBtnItem"),
				new Tuple<Func<ActionItem, object>, string>((ActionItem P_0) => P_0.RadioBtnItem, "GroupName")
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
			radioButton.SetBinding(RadioButton.GroupNameProperty, typedBinding5);
			bindingExtension6.Path = "RadioBtnItem.Value";
			bindingExtension6.TypedBinding = new TypedBinding<ActionItem, string>((ActionItem P_0) =>
			{
				object obj = P_0;
				if (obj != null)
				{
					obj = ((ActionItem)obj).RadioBtnItem;
					if (obj != null)
					{
						return (((RadioButtonItem)obj).Value, true);
					}
				}
				return ((string, bool))default;
			}, (ActionItem P_0, string P_1) =>
			{
				object obj = P_0;
				if (obj != null)
				{
					obj = ((ActionItem)obj).RadioBtnItem;
					if (obj != null)
					{
						((RadioButtonItem)obj).Value = P_1;
					}
				}
			}, new Tuple<Func<ActionItem, object>, string>[2]
			{
				new Tuple<Func<ActionItem, object>, string>((ActionItem P_0) => P_0, "RadioBtnItem"),
				new Tuple<Func<ActionItem, object>, string>((ActionItem P_0) => P_0.RadioBtnItem, "Value")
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
			radioButton.SetBinding(RadioButton.ValueProperty, typedBinding6);
			radioButton.SetValue(TemplatedView.PaddingProperty, new Thickness(0.0));
			radioButton.SetValue(View.VerticalOptionsProperty, LayoutOptions.Center);
			dynamicResourceExtension11.Key = "BgFrameContent";
			XamlServiceProvider xamlServiceProvider11 = new XamlServiceProvider();
			xamlServiceProvider11.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(103, 49)));
			DynamicResource dynamicResource11 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension11).ProvideValue((IServiceProvider)xamlServiceProvider11);
			((IDynamicResourceHandler)radioButton).SetDynamicResource(VisualElement.BackgroundProperty, dynamicResource11.Key);
			radioButton.CheckedChanged += root2.OnRadioButtonCheckedChanged;
			grid4.Children.Add(radioButton);
			return grid4;
		};
		collectionView.SetValue(ItemsView.ItemTemplateProperty, dataTemplate2);
		verticalStackLayout.Children.Add(collectionView);
		scrollView.Content = verticalStackLayout;
		grid2.Children.Add(scrollView);
		grid3.Children.Add(grid2);
		stackLayout.SetValue(Grid.RowProperty, 3);
		stackLayout.SetValue(View.MarginProperty, new Thickness(20.0));
		stackLayout.SetValue(StackLayout.OrientationProperty, StackOrientation.Vertical);
		dynamicResourceExtension7.Key = "BNTC";
		XamlServiceProvider xamlServiceProvider7 = new XamlServiceProvider();
		xamlServiceProvider7.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(118, 25)));
		DynamicResource dynamicResource7 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension7).ProvideValue((IServiceProvider)xamlServiceProvider7);
		((IDynamicResourceHandler)button).SetDynamicResource(Button.TextProperty, dynamicResource7.Key);
		bindingExtension2.Path = "ContinueCommand";
		bindingExtension2.TypedBinding = new TypedBinding<TypeClarificationViewModel, ICommand>((TypeClarificationViewModel P_0) => (P_0 != null) ? (P_0.ContinueCommand, true) : default((ICommand, bool)), null, new Tuple<Func<TypeClarificationViewModel, object>, string>[1]
		{
			new Tuple<Func<TypeClarificationViewModel, object>, string>((TypeClarificationViewModel P_0) => P_0, "ContinueCommand")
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
		button.SetBinding(Button.CommandProperty, typedBinding2);
		dynamicResourceExtension8.Key = "PrimaryButtonStyle";
		XamlServiceProvider xamlServiceProvider8 = new XamlServiceProvider();
		xamlServiceProvider8.Add(typeof(IXmlLineInfoProvider), new XmlLineInfoProvider(new XmlLineInfo(120, 25)));
		DynamicResource dynamicResource8 = ((IMarkupExtension<DynamicResource>)dynamicResourceExtension8).ProvideValue((IServiceProvider)xamlServiceProvider8);
		((IDynamicResourceHandler)button).SetDynamicResource(VisualElement.StyleProperty, dynamicResource8.Key);
		button.SetValue(Element.AutomationIdProperty, "BtnTypeClarification");
		stackLayout.Children.Add(button);
		grid3.Children.Add(stackLayout);
		typeClarification.SetValue(ContentPage.ContentProperty, grid3);
	}
}
