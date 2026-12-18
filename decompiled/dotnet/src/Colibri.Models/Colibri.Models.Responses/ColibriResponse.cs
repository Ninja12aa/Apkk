using System.Collections.Generic;
using Colibri.Models.Models;

namespace Colibri.Models.Responses;

public class ColibriResponse<T>
{
	public T Data { get; private set; }

	public bool Success { get; private set; }

	public IEnumerable<ColibriError> Errors { get; private set; }

	public ColibriResponse(ColibriError error)
	{
		Success = false;
		Errors = new List<ColibriError> { error };
	}

	public ColibriResponse(IEnumerable<ColibriError> errors)
	{
		Success = false;
		Errors = errors;
	}

	public ColibriResponse(T data)
	{
		Data = data;
		Success = true;
	}

	public ColibriResponse(ColibriError error, T data)
	{
		Success = false;
		Errors = new List<ColibriError> { error };
		Data = data;
	}

	public ColibriResponse(IEnumerable<ColibriError> errors, T data)
	{
		Success = false;
		Errors = errors;
		Data = data;
	}
}
