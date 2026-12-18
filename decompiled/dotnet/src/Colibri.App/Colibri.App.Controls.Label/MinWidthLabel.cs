using System;
using Microsoft.Maui.Controls;
using Microsoft.Maui.Graphics;

namespace Colibri.App.Controls.Label;

public class MinWidthLabel : Microsoft.Maui.Controls.Label
{
	public static readonly BindableProperty MinWidthProperty = BindableProperty.Create("MinWidth", typeof(double), typeof(MinWidthLabel), 0.0, BindingMode.OneWay, null, (BindableObject s, object o, object n) =>
	{
		((MinWidthLabel)s).InvalidateMeasure();
	});

	public static readonly BindableProperty WidthMarginProperty = BindableProperty.Create("WidthMargin", typeof(double), typeof(MinWidthLabel), 0.0, BindingMode.OneWay, null, (BindableObject s, object o, object n) =>
	{
		((MinWidthLabel)s).InvalidateMeasure();
	});

	public double MinWidth
	{
		get
		{
			return (double)GetValue(MinWidthProperty);
		}
		set
		{
			SetValue(MinWidthProperty, value);
		}
	}

	public double WidthMargin
	{
		get
		{
			return (double)GetValue(WidthMarginProperty);
		}
		set
		{
			SetValue(WidthMarginProperty, value);
		}
	}

	protected override Size MeasureOverride(double widthConstraint, double heightConstraint)
	{
		Size size = base.MeasureOverride(widthConstraint, heightConstraint);
		return new Size(Math.Max(MinWidth, size.Width + WidthMargin), size.Height);
	}
}
