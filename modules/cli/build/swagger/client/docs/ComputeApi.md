# ComputeApi

All URIs are relative to *http://localhost:10300*

| Method | HTTP request | Description |
|------------- | ------------- | -------------|
| [**cancelJob**](ComputeApi.md#cancelJob) | **DELETE** /management/v1/compute/jobs/{jobId} | Cancel job |
| [**jobState**](ComputeApi.md#jobState) | **GET** /management/v1/compute/jobs/{jobId} | Retrieve job state |
| [**jobStates**](ComputeApi.md#jobStates) | **GET** /management/v1/compute/jobs | Retrieve all job states |
| [**updatePriority**](ComputeApi.md#updatePriority) | **PUT** /management/v1/compute/jobs/{jobId}/priority | Update job priority |


<a id="cancelJob"></a>
# **cancelJob**
> cancelJob(jobId)

Cancel job

Cancels a specific compute job identified by jobId.

### Example
```java
// Import classes:
import org.apache.ignite.rest.client.invoker.ApiClient;
import org.apache.ignite.rest.client.invoker.ApiException;
import org.apache.ignite.rest.client.invoker.Configuration;
import org.apache.ignite.rest.client.invoker.auth.*;
import org.apache.ignite.rest.client.invoker.models.*;
import org.apache.ignite.rest.client.api.ComputeApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:10300");
    
    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("YOUR USERNAME");
    basicAuth.setPassword("YOUR PASSWORD");

    ComputeApi apiInstance = new ComputeApi(defaultClient);
    UUID jobId = UUID.randomUUID(); // UUID | The unique identifier of the compute job.
    try {
      apiInstance.cancelJob(jobId);
    } catch (ApiException e) {
      System.err.println("Exception when calling ComputeApi#cancelJob");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters

| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **jobId** | **UUID**| The unique identifier of the compute job. | |

### Return type

null (empty response body)

### Authorization

[basicAuth](../README.md#basicAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successfully cancelled the job. |  -  |
| **404** | Compute job not found. |  -  |
| **409** | Compute job is in an illegal state. |  -  |

<a id="jobState"></a>
# **jobState**
> JobState jobState(jobId)

Retrieve job state

Fetches the current state of a specific compute job identified by jobId.

### Example
```java
// Import classes:
import org.apache.ignite.rest.client.invoker.ApiClient;
import org.apache.ignite.rest.client.invoker.ApiException;
import org.apache.ignite.rest.client.invoker.Configuration;
import org.apache.ignite.rest.client.invoker.auth.*;
import org.apache.ignite.rest.client.invoker.models.*;
import org.apache.ignite.rest.client.api.ComputeApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:10300");
    
    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("YOUR USERNAME");
    basicAuth.setPassword("YOUR PASSWORD");

    ComputeApi apiInstance = new ComputeApi(defaultClient);
    UUID jobId = UUID.randomUUID(); // UUID | The unique identifier of the compute job.
    try {
      JobState result = apiInstance.jobState(jobId);
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ComputeApi#jobState");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters

| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **jobId** | **UUID**| The unique identifier of the compute job. | |

### Return type

[**JobState**](JobState.md)

### Authorization

[basicAuth](../README.md#basicAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successfully retrieved the job state. |  -  |
| **404** | Compute job not found. |  -  |

<a id="jobStates"></a>
# **jobStates**
> List&lt;JobState&gt; jobStates()

Retrieve all job states

Fetches the current states of all compute jobs.

### Example
```java
// Import classes:
import org.apache.ignite.rest.client.invoker.ApiClient;
import org.apache.ignite.rest.client.invoker.ApiException;
import org.apache.ignite.rest.client.invoker.Configuration;
import org.apache.ignite.rest.client.invoker.auth.*;
import org.apache.ignite.rest.client.invoker.models.*;
import org.apache.ignite.rest.client.api.ComputeApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:10300");
    
    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("YOUR USERNAME");
    basicAuth.setPassword("YOUR PASSWORD");

    ComputeApi apiInstance = new ComputeApi(defaultClient);
    try {
      List<JobState> result = apiInstance.jobStates();
      System.out.println(result);
    } catch (ApiException e) {
      System.err.println("Exception when calling ComputeApi#jobStates");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters
This endpoint does not need any parameter.

### Return type

[**List&lt;JobState&gt;**](JobState.md)

### Authorization

[basicAuth](../README.md#basicAuth)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successfully retrieved job states. |  -  |

<a id="updatePriority"></a>
# **updatePriority**
> updatePriority(jobId, updateJobPriorityBody)

Update job priority

Updates the priority of a specific compute job identified by jobId.

### Example
```java
// Import classes:
import org.apache.ignite.rest.client.invoker.ApiClient;
import org.apache.ignite.rest.client.invoker.ApiException;
import org.apache.ignite.rest.client.invoker.Configuration;
import org.apache.ignite.rest.client.invoker.auth.*;
import org.apache.ignite.rest.client.invoker.models.*;
import org.apache.ignite.rest.client.api.ComputeApi;

public class Example {
  public static void main(String[] args) {
    ApiClient defaultClient = Configuration.getDefaultApiClient();
    defaultClient.setBasePath("http://localhost:10300");
    
    // Configure HTTP basic authorization: basicAuth
    HttpBasicAuth basicAuth = (HttpBasicAuth) defaultClient.getAuthentication("basicAuth");
    basicAuth.setUsername("YOUR USERNAME");
    basicAuth.setPassword("YOUR PASSWORD");

    ComputeApi apiInstance = new ComputeApi(defaultClient);
    UUID jobId = UUID.randomUUID(); // UUID | The unique identifier of the compute job.
    UpdateJobPriorityBody updateJobPriorityBody = new UpdateJobPriorityBody(); // UpdateJobPriorityBody | The new priority data for the job.
    try {
      apiInstance.updatePriority(jobId, updateJobPriorityBody);
    } catch (ApiException e) {
      System.err.println("Exception when calling ComputeApi#updatePriority");
      System.err.println("Status code: " + e.getCode());
      System.err.println("Reason: " + e.getResponseBody());
      System.err.println("Response headers: " + e.getResponseHeaders());
      e.printStackTrace();
    }
  }
}
```

### Parameters

| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **jobId** | **UUID**| The unique identifier of the compute job. | |
| **updateJobPriorityBody** | [**UpdateJobPriorityBody**](UpdateJobPriorityBody.md)| The new priority data for the job. | |

### Return type

null (empty response body)

### Authorization

[basicAuth](../README.md#basicAuth)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

### HTTP response details
| Status code | Description | Response headers |
|-------------|-------------|------------------|
| **200** | Successfully updated job priority. |  -  |
| **404** | Compute job not found. |  -  |
| **409** | Compute job is in an illegal state. |  -  |

