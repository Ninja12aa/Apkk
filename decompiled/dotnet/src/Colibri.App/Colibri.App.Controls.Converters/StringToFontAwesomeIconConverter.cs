using System;
using System.Globalization;
using Colibri.App.Models;
using Microsoft.Maui.Controls;

namespace Colibri.App.Controls.Converters;

public class StringToFontAwesomeIconConverter : IValueConverter
{
	public object Convert(object value, Type targetType, object parameter, CultureInfo culture)
	{
		return FontAwesomeIcons.GetIcon((string)value);
	}

	public object ConvertBack(object value, Type targetType, object parameter, CultureInfo culture)
	{
		throw new NotImplementedException();
	}
}
