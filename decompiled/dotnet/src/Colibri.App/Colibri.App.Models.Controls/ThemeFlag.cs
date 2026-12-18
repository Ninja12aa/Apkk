using CommunityToolkit.Mvvm.Messaging.Messages;

namespace Colibri.App.Models.Controls;

public class ThemeFlag : ValueChangedMessage<string>
{
	public ThemeFlag(string value)
		: base(value)
	{
	}
}
