using System.Collections.Generic;
using Colibri.Models.Models;

namespace Colibri.Models.Responses;

public class PublisherResponse<T> : ColibriResponse<T>
{
	public PublisherResponse(ColibriError error)
		: base(error)
	{
	}

	public PublisherResponse(IEnumerable<ColibriError> errors)
		: base(errors)
	{
	}

	public PublisherResponse(T data)
		: base(data)
	{
	}
}
