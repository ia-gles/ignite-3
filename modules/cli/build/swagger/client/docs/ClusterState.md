

# ClusterState

Information about current cluster state.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**cmgNodes** | **List&lt;String&gt;** | List of cluster management group nodes. These nodes are responsible for maintaining RAFT cluster topology. |  [optional] |
|**msNodes** | **List&lt;String&gt;** | List of metastorage nodes. These nodes are responsible for storing RAFT cluster metadata. |  [optional] |
|**igniteVersion** | **String** | Version of Apache Ignite that the cluster was created on. |  [optional] |
|**clusterTag** | [**ClusterStateClusterTag**](ClusterStateClusterTag.md) |  |  [optional] |
|**formerClusterIds** | **List&lt;UUID&gt;** | IDs the cluster had before. |  [optional] |



