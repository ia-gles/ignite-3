

# ResetClusterRequest

Reset cluster.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**cmgNodeNames** | **List&lt;String&gt;** | Names of the proposed CMG nodes. Optional if the MG group is being repaired. If not specified, the current CMG nodes are used. |  [optional] |
|**metastorageReplicationFactor** | **Integer** | Number of nodes in the voting member set of the Metastorage RAFT group. |  [optional] |



