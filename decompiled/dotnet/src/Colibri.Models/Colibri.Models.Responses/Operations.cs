using System;
using System.Runtime.Serialization;
using Colibri.Models.Models.Movements;
using Colibri.Models.Models.Products;

namespace Colibri.Models.Responses;

public class Operations
{
	[DataMember]
	public bool MovementType { get; set; }

	[DataMember]
	public string MovementDescription { get; set; }

	[DataMember]
	public string TransactionType { get; set; }

	[DataMember]
	public string Amount { get; set; }

	[DataMember]
	public DateTime MovementDate { get; set; }

	[DataMember]
	public string AuthorizationNumber { get; set; }

	[DataMember]
	public string BroxelProductCode { get; set; }

	[DataMember]
	public string CustomerSourceKey { get; set; }

	[DataMember]
	public Status Status { get; set; }

	[DataMember]
	public long ProcessorTransaccionID { get; set; }

	[DataMember]
	public bool AllowsClarification { get; set; }

	[DataMember]
	public short TransactionTypeId { get; set; }

	[DataMember]
	public string ClarificationTypeAllowed { get; set; }

	[DataMember]
	public Currency Currency { get; set; }

	[DataMember]
	public string PocketCode { get; set; }

	[DataMember]
	public string PocketName { get; set; }

	[DataMember]
	public string FolioClarification { get; set; }

	[DataMember]
	public int? ClarificationTypeId { get; set; }

	[DataMember]
	public string FolioExpense { get; set; }
}
