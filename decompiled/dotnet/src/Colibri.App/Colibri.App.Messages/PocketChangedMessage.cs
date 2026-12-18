using Colibri.App.Models.Home;
using CommunityToolkit.Mvvm.Messaging.Messages;

namespace Colibri.App.Messages;

public class PocketChangedMessage : ValueChangedMessage<Pocket>
{
	public PocketChangedMessage(Pocket value)
		: base(value)
	{
	}
}
