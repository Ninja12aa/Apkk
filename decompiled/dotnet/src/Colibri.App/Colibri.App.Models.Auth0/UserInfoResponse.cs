using Colibri.App.Models.Security;

namespace Colibri.App.Models.Auth0;

public class UserInfoResponse : ResponseBaseSso
{
	public UserData UserData { get; set; }
}
