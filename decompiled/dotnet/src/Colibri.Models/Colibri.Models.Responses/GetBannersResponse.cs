using System.Collections.Generic;

namespace Colibri.Models.Responses;

public class GetBannersResponse
{
	public List<Banner> Banners { get; set; } = new List<Banner>();
}
