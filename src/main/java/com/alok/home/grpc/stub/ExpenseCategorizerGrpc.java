package com.alok.home.grpc.stub;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.66.0)",
    comments = "Source: src/main/resources/proto/expenseCategorizer.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class ExpenseCategorizerGrpc {

  private ExpenseCategorizerGrpc() {}

  public static final java.lang.String SERVICE_NAME = "interface.grpc.servicer.ExpenseCategorizer";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.alok.home.grpc.stub.ExpenseCategorizerOuterClass.ExpenseCategorizationRequest,
      com.alok.home.grpc.stub.ExpenseCategorizerOuterClass.ExpenseCategorizationResponse> getGetExpenseCategoryMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "getExpenseCategory",
      requestType = com.alok.home.grpc.stub.ExpenseCategorizerOuterClass.ExpenseCategorizationRequest.class,
      responseType = com.alok.home.grpc.stub.ExpenseCategorizerOuterClass.ExpenseCategorizationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
  public static io.grpc.MethodDescriptor<com.alok.home.grpc.stub.ExpenseCategorizerOuterClass.ExpenseCategorizationRequest,
      com.alok.home.grpc.stub.ExpenseCategorizerOuterClass.ExpenseCategorizationResponse> getGetExpenseCategoryMethod() {
    io.grpc.MethodDescriptor<com.alok.home.grpc.stub.ExpenseCategorizerOuterClass.ExpenseCategorizationRequest, com.alok.home.grpc.stub.ExpenseCategorizerOuterClass.ExpenseCategorizationResponse> getGetExpenseCategoryMethod;
    if ((getGetExpenseCategoryMethod = ExpenseCategorizerGrpc.getGetExpenseCategoryMethod) == null) {
      synchronized (ExpenseCategorizerGrpc.class) {
        if ((getGetExpenseCategoryMethod = ExpenseCategorizerGrpc.getGetExpenseCategoryMethod) == null) {
          ExpenseCategorizerGrpc.getGetExpenseCategoryMethod = getGetExpenseCategoryMethod =
              io.grpc.MethodDescriptor.<com.alok.home.grpc.stub.ExpenseCategorizerOuterClass.ExpenseCategorizationRequest, com.alok.home.grpc.stub.ExpenseCategorizerOuterClass.ExpenseCategorizationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.BIDI_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "getExpenseCategory"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.alok.home.grpc.stub.ExpenseCategorizerOuterClass.ExpenseCategorizationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.alok.home.grpc.stub.ExpenseCategorizerOuterClass.ExpenseCategorizationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ExpenseCategorizerMethodDescriptorSupplier("getExpenseCategory"))
              .build();
        }
      }
    }
    return getGetExpenseCategoryMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.alok.home.grpc.stub.ExpenseCategorizerOuterClass.ExpenseCategorizationRequest,
      com.alok.home.grpc.stub.ExpenseCategorizerOuterClass.ExpenseCategorizationResponse> getGetExpenseCategoryUnaryMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "getExpenseCategoryUnary",
      requestType = com.alok.home.grpc.stub.ExpenseCategorizerOuterClass.ExpenseCategorizationRequest.class,
      responseType = com.alok.home.grpc.stub.ExpenseCategorizerOuterClass.ExpenseCategorizationResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.alok.home.grpc.stub.ExpenseCategorizerOuterClass.ExpenseCategorizationRequest,
      com.alok.home.grpc.stub.ExpenseCategorizerOuterClass.ExpenseCategorizationResponse> getGetExpenseCategoryUnaryMethod() {
    io.grpc.MethodDescriptor<com.alok.home.grpc.stub.ExpenseCategorizerOuterClass.ExpenseCategorizationRequest, com.alok.home.grpc.stub.ExpenseCategorizerOuterClass.ExpenseCategorizationResponse> getGetExpenseCategoryUnaryMethod;
    if ((getGetExpenseCategoryUnaryMethod = ExpenseCategorizerGrpc.getGetExpenseCategoryUnaryMethod) == null) {
      synchronized (ExpenseCategorizerGrpc.class) {
        if ((getGetExpenseCategoryUnaryMethod = ExpenseCategorizerGrpc.getGetExpenseCategoryUnaryMethod) == null) {
          ExpenseCategorizerGrpc.getGetExpenseCategoryUnaryMethod = getGetExpenseCategoryUnaryMethod =
              io.grpc.MethodDescriptor.<com.alok.home.grpc.stub.ExpenseCategorizerOuterClass.ExpenseCategorizationRequest, com.alok.home.grpc.stub.ExpenseCategorizerOuterClass.ExpenseCategorizationResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "getExpenseCategoryUnary"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.alok.home.grpc.stub.ExpenseCategorizerOuterClass.ExpenseCategorizationRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.alok.home.grpc.stub.ExpenseCategorizerOuterClass.ExpenseCategorizationResponse.getDefaultInstance()))
              .setSchemaDescriptor(new ExpenseCategorizerMethodDescriptorSupplier("getExpenseCategoryUnary"))
              .build();
        }
      }
    }
    return getGetExpenseCategoryUnaryMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static ExpenseCategorizerStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExpenseCategorizerStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExpenseCategorizerStub>() {
        @java.lang.Override
        public ExpenseCategorizerStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExpenseCategorizerStub(channel, callOptions);
        }
      };
    return ExpenseCategorizerStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static ExpenseCategorizerBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExpenseCategorizerBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExpenseCategorizerBlockingStub>() {
        @java.lang.Override
        public ExpenseCategorizerBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExpenseCategorizerBlockingStub(channel, callOptions);
        }
      };
    return ExpenseCategorizerBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static ExpenseCategorizerFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<ExpenseCategorizerFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<ExpenseCategorizerFutureStub>() {
        @java.lang.Override
        public ExpenseCategorizerFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new ExpenseCategorizerFutureStub(channel, callOptions);
        }
      };
    return ExpenseCategorizerFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default io.grpc.stub.StreamObserver<com.alok.home.grpc.stub.ExpenseCategorizerOuterClass.ExpenseCategorizationRequest> getExpenseCategory(
        io.grpc.stub.StreamObserver<com.alok.home.grpc.stub.ExpenseCategorizerOuterClass.ExpenseCategorizationResponse> responseObserver) {
      return io.grpc.stub.ServerCalls.asyncUnimplementedStreamingCall(getGetExpenseCategoryMethod(), responseObserver);
    }

    /**
     */
    default void getExpenseCategoryUnary(com.alok.home.grpc.stub.ExpenseCategorizerOuterClass.ExpenseCategorizationRequest request,
        io.grpc.stub.StreamObserver<com.alok.home.grpc.stub.ExpenseCategorizerOuterClass.ExpenseCategorizationResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetExpenseCategoryUnaryMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service ExpenseCategorizer.
   */
  public static abstract class ExpenseCategorizerImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return ExpenseCategorizerGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service ExpenseCategorizer.
   */
  public static final class ExpenseCategorizerStub
      extends io.grpc.stub.AbstractAsyncStub<ExpenseCategorizerStub> {
    private ExpenseCategorizerStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExpenseCategorizerStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExpenseCategorizerStub(channel, callOptions);
    }

    /**
     */
    public io.grpc.stub.StreamObserver<com.alok.home.grpc.stub.ExpenseCategorizerOuterClass.ExpenseCategorizationRequest> getExpenseCategory(
        io.grpc.stub.StreamObserver<com.alok.home.grpc.stub.ExpenseCategorizerOuterClass.ExpenseCategorizationResponse> responseObserver) {
      return io.grpc.stub.ClientCalls.asyncBidiStreamingCall(
          getChannel().newCall(getGetExpenseCategoryMethod(), getCallOptions()), responseObserver);
    }

    /**
     */
    public void getExpenseCategoryUnary(com.alok.home.grpc.stub.ExpenseCategorizerOuterClass.ExpenseCategorizationRequest request,
        io.grpc.stub.StreamObserver<com.alok.home.grpc.stub.ExpenseCategorizerOuterClass.ExpenseCategorizationResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetExpenseCategoryUnaryMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service ExpenseCategorizer.
   */
  public static final class ExpenseCategorizerBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<ExpenseCategorizerBlockingStub> {
    private ExpenseCategorizerBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExpenseCategorizerBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExpenseCategorizerBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.alok.home.grpc.stub.ExpenseCategorizerOuterClass.ExpenseCategorizationResponse getExpenseCategoryUnary(com.alok.home.grpc.stub.ExpenseCategorizerOuterClass.ExpenseCategorizationRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetExpenseCategoryUnaryMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service ExpenseCategorizer.
   */
  public static final class ExpenseCategorizerFutureStub
      extends io.grpc.stub.AbstractFutureStub<ExpenseCategorizerFutureStub> {
    private ExpenseCategorizerFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected ExpenseCategorizerFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new ExpenseCategorizerFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.alok.home.grpc.stub.ExpenseCategorizerOuterClass.ExpenseCategorizationResponse> getExpenseCategoryUnary(
        com.alok.home.grpc.stub.ExpenseCategorizerOuterClass.ExpenseCategorizationRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetExpenseCategoryUnaryMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_EXPENSE_CATEGORY_UNARY = 0;
  private static final int METHODID_GET_EXPENSE_CATEGORY = 1;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AsyncService serviceImpl;
    private final int methodId;

    MethodHandlers(AsyncService serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_EXPENSE_CATEGORY_UNARY:
          serviceImpl.getExpenseCategoryUnary((com.alok.home.grpc.stub.ExpenseCategorizerOuterClass.ExpenseCategorizationRequest) request,
              (io.grpc.stub.StreamObserver<com.alok.home.grpc.stub.ExpenseCategorizerOuterClass.ExpenseCategorizationResponse>) responseObserver);
          break;
        default:
          throw new AssertionError();
      }
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_EXPENSE_CATEGORY:
          return (io.grpc.stub.StreamObserver<Req>) serviceImpl.getExpenseCategory(
              (io.grpc.stub.StreamObserver<com.alok.home.grpc.stub.ExpenseCategorizerOuterClass.ExpenseCategorizationResponse>) responseObserver);
        default:
          throw new AssertionError();
      }
    }
  }

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getGetExpenseCategoryMethod(),
          io.grpc.stub.ServerCalls.asyncBidiStreamingCall(
            new MethodHandlers<
              com.alok.home.grpc.stub.ExpenseCategorizerOuterClass.ExpenseCategorizationRequest,
              com.alok.home.grpc.stub.ExpenseCategorizerOuterClass.ExpenseCategorizationResponse>(
                service, METHODID_GET_EXPENSE_CATEGORY)))
        .addMethod(
          getGetExpenseCategoryUnaryMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.alok.home.grpc.stub.ExpenseCategorizerOuterClass.ExpenseCategorizationRequest,
              com.alok.home.grpc.stub.ExpenseCategorizerOuterClass.ExpenseCategorizationResponse>(
                service, METHODID_GET_EXPENSE_CATEGORY_UNARY)))
        .build();
  }

  private static abstract class ExpenseCategorizerBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    ExpenseCategorizerBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.alok.home.grpc.stub.ExpenseCategorizerOuterClass.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("ExpenseCategorizer");
    }
  }

  private static final class ExpenseCategorizerFileDescriptorSupplier
      extends ExpenseCategorizerBaseDescriptorSupplier {
    ExpenseCategorizerFileDescriptorSupplier() {}
  }

  private static final class ExpenseCategorizerMethodDescriptorSupplier
      extends ExpenseCategorizerBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    ExpenseCategorizerMethodDescriptorSupplier(java.lang.String methodName) {
      this.methodName = methodName;
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
      return getServiceDescriptor().findMethodByName(methodName);
    }
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (ExpenseCategorizerGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new ExpenseCategorizerFileDescriptorSupplier())
              .addMethod(getGetExpenseCategoryMethod())
              .addMethod(getGetExpenseCategoryUnaryMethod())
              .build();
        }
      }
    }
    return result;
  }
}
