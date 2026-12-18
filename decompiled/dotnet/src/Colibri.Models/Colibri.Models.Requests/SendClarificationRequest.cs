using System;
using Colibri.Models.Models.Movements;

namespace Colibri.Models.Requests;

public class SendClarificationRequest
{
	public string Description { get; set; }

	public string AccountNumberCC { get; set; }

	public string CardNumberCC { get; set; }

	public string CustomerKeyCC { get; set; }

	public string ProductCodeCC { get; set; }

	public bool ItIsCalledWithAccount { get; set; }

	public int ChannelInput { get; set; }

	public int IdTypeService { get; set; }

	public int SubCategory { get; set; }

	public int Category { get; set; }

	public string Mail { get; set; }

	public string Commerce { get; set; }

	public decimal Amount { get; set; }

	public DateTime Date { get; set; }

	public string Reference { get; set; }

	public string Telephone { get; set; }

	public string Lada { get; set; }

	public string AnalystName { get; set; }

	public string Name { get; set; }

	public int IdCallsProvider { get; set; }

	public Clarification Clarification { get; set; }
}
