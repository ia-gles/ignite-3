

# Problem

Extended description of the problem with the request.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**title** | **String** | Short summary of the issue. |  [optional] |
|**status** | **Integer** | Returned HTTP status code. |  [optional] |
|**code** | **String** | Ignite 3 error code. |  [optional] |
|**type** | **String** | URI to documentation regarding the issue. |  [optional] |
|**detail** | **String** | Extended explanation of the issue. |  [optional] |
|**node** | **String** | Name of the node the issue happened on. |  [optional] |
|**traceId** | **UUID** | Unique issue identifier. This identifier can be used to find logs related to the issue. |  [optional] |
|**invalidParams** | [**List&lt;InvalidParam&gt;**](InvalidParam.md) | A list of parameters that did not pass validation and the reason for it. |  [optional] |



