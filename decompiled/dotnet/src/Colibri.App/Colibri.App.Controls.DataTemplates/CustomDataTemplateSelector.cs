using Colibri.App.Helpers;
using Microsoft.Maui.Controls;

namespace Colibri.App.Controls.DataTemplates;

public class CustomDataTemplateSelector : DataTemplateSelector
{
	public DataTemplate ImageDetailCellWithFullAction { get; set; }

	public DataTemplate DetailCellWithFullAction { get; set; }

	protected override DataTemplate OnSelectTemplate(object item, BindableObject container)
	{
		object propertyValue = PropertyAccessor.GetPropertyValue(item, "CustomDataTemplate");
		if (propertyValue is int)
		{
			if (propertyValue is int num)
			{
				switch (num)
				{
				case 0:
					return ImageDetailCellWithFullAction;
				case 1:
					return DetailCellWithFullAction;
				}
			}
			return DetailCellWithFullAction;
		}
		return DetailCellWithFullAction;
	}
}
