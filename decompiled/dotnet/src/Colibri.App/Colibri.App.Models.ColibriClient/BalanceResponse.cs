using Colibri.Models.Responses;

namespace Colibri.App.Models.ColibriClient;

public class BalanceResponse : ResponseBaseColibri
{
	public GetBalanceResponse Data { get; set; }
}
