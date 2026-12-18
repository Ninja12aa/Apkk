using System;
using System.ComponentModel;
using System.Reflection;

namespace Colibri.App.Helpers;

public static class EnumDescriptionConverter
{
	public static T GetEnumByDescription<T>(string description)
	{
		if (string.IsNullOrEmpty(description))
		{
			return default;
		}
		foreach (object value in Enum.GetValues(typeof(T)))
		{
			FieldInfo field = value.GetType().GetField(value.ToString());
			DescriptionAttribute descriptionAttribute = (DescriptionAttribute)Attribute.GetCustomAttribute(field, typeof(DescriptionAttribute));
			if (descriptionAttribute != null && descriptionAttribute.Description == description)
			{
				return (T)value;
			}
		}
		return default;
	}

	public static string GetEnumDescription(this Enum enumValue)
	{
		FieldInfo field = enumValue.GetType().GetField(enumValue.ToString());
		if (field == null)
		{
			return enumValue.ToString();
		}
		if (Attribute.GetCustomAttribute(field, typeof(DescriptionAttribute)) is DescriptionAttribute descriptionAttribute)
		{
			return descriptionAttribute.Description;
		}
		return enumValue.ToString();
	}
}
