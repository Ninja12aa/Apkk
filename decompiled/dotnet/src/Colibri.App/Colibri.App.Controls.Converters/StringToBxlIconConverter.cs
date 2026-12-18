using System;
using System.Globalization;
using Colibri.App.Models;
using Microsoft.Maui.Controls;

namespace Colibri.App.Controls.Converters;

public class StringToBxlIconConverter : IValueConverter
{
	public object Convert(object value, Type targetType, object parameter, CultureInfo culture)
	{
		return BxlIcons.GetIcon((string)value);
	}

	public object ConvertBack(object value, Type targetType, object parameter, CultureInfo culture)
	{
		throw new NotImplementedException();
	}
}
