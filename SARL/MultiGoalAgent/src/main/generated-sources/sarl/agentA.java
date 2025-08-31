import io.sarl.api.core.DefaultContextInteractions;
import io.sarl.api.core.Destroy;
import io.sarl.api.core.Initialize;
import io.sarl.api.core.Logging;
import io.sarl.lang.core.Agent;
import io.sarl.lang.core.AtomicSkillReference;
import io.sarl.lang.core.DynamicSkillProvider;
import io.sarl.lang.core.Event;
import io.sarl.lang.core.annotation.ImportedCapacityFeature;
import io.sarl.lang.core.annotation.PerceptGuardEvaluator;
import io.sarl.lang.core.annotation.SarlElementType;
import io.sarl.lang.core.annotation.SarlSpecification;
import io.sarl.lang.core.annotation.SyntheticMember;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import org.eclipse.xtext.xbase.lib.Extension;
import org.eclipse.xtext.xbase.lib.Pure;

@SarlSpecification("0.13")
@SarlElementType(19)
@SuppressWarnings("all")
public class agentA extends Agent {
  private ScheduledExecutorService scheduler;

  private int currentTaskId = 1;

  private Long startTime = Long.valueOf(0L);

  private int totalTasks = 5;

  private int completedTasks = 0;

  private void $behaviorUnit$Initialize$0(final Initialize occurrence) {
    Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
    _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER.info("[AgentA] AgentA started");
    this.startTime = Long.valueOf(System.currentTimeMillis());
    this.scheduler = Executors.newScheduledThreadPool(1);
    this.startTask(this.currentTaskId);
  }

  protected ScheduledFuture<Object> startTask(final int taskId) {
    ScheduledFuture<Object> _xifexpression = null;
    if ((taskId == 1)) {
      ScheduledFuture<Object> _xblockexpression = null;
      {
        Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
        _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER.info("[AgentA] Task 1 - Even Numbers till 100");
        final Runnable _function = () -> {
          this.printEvenNumbers(2, 100);
        };
        _xblockexpression = this.executeTask(_function, 100);
      }
      _xifexpression = _xblockexpression;
    } else {
      ScheduledFuture<Object> _xifexpression_1 = null;
      if ((taskId == 2)) {
        ScheduledFuture<Object> _xblockexpression_1 = null;
        {
          Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
          _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER.info("[AgentA] Task 2 - Multiplication of 2 table");
          final Runnable _function = () -> {
            this.printTable(2, 1, 200);
          };
          _xblockexpression_1 = this.executeTask(_function, 200);
        }
        _xifexpression_1 = _xblockexpression_1;
      } else {
        ScheduledFuture<Object> _xifexpression_2 = null;
        if ((taskId == 3)) {
          ScheduledFuture<Object> _xblockexpression_2 = null;
          {
            Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
            _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER.info("[AgentA] Task 3 - Print Numbers till 300");
            final Runnable _function = () -> {
              this.printNumbers(1, 300);
            };
            _xblockexpression_2 = this.executeTask(_function, 300);
          }
          _xifexpression_2 = _xblockexpression_2;
        } else {
          ScheduledFuture<Object> _xifexpression_3 = null;
          if ((taskId == 4)) {
            ScheduledFuture<Object> _xblockexpression_3 = null;
            {
              Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
              _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER.info("[AgentA] Task 4 - Multiplication of 4 table");
              final Runnable _function = () -> {
                this.printTable(4, 1, 100);
              };
              _xblockexpression_3 = this.executeTask(_function, 100);
            }
            _xifexpression_3 = _xblockexpression_3;
          } else {
            ScheduledFuture<Object> _xifexpression_4 = null;
            if ((taskId == 5)) {
              ScheduledFuture<Object> _xblockexpression_4 = null;
              {
                Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
                _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER.info("[AgentA] Task 5 - Arithmetic Operations up to 500");
                final Runnable _function = () -> {
                  this.arithmeticOperations(1);
                };
                _xblockexpression_4 = this.executeTask(_function, 500);
              }
              _xifexpression_4 = _xblockexpression_4;
            } else {
              this.finalizeExecution();
            }
            _xifexpression_3 = _xifexpression_4;
          }
          _xifexpression_2 = _xifexpression_3;
        }
        _xifexpression_1 = _xifexpression_2;
      }
      _xifexpression = _xifexpression_1;
    }
    return _xifexpression;
  }

  protected ScheduledFuture<Object> executeTask(final Runnable task, final int durationInSeconds) {
    ScheduledFuture<Object> _xblockexpression = null;
    {
      this.scheduler.schedule(task, 0, TimeUnit.SECONDS);
      final Callable<Object> _function = () -> {
        return this.onTaskCompleted();
      };
      _xblockexpression = this.scheduler.<Object>schedule(_function, (durationInSeconds + 1), TimeUnit.SECONDS);
    }
    return _xblockexpression;
  }

  protected Object onTaskCompleted() {
    Object _xblockexpression = null;
    {
      this.completedTasks = (this.completedTasks + 1);
      Object _xifexpression = null;
      if ((this.completedTasks < this.totalTasks)) {
        Object _xblockexpression_1 = null;
        {
          this.currentTaskId = (this.currentTaskId + 1);
          _xblockexpression_1 = this.startTask(this.currentTaskId);
        }
        _xifexpression = _xblockexpression_1;
      } else {
        this.finalizeExecution();
      }
      _xblockexpression = _xifexpression;
    }
    return _xblockexpression;
  }

  protected void finalizeExecution() {
    long _currentTimeMillis = System.currentTimeMillis();
    final long executionTime = (_currentTimeMillis - ((this.startTime) == null ? 0 : (this.startTime).longValue()));
    final Runtime runtime = Runtime.getRuntime();
    long _talMemory = runtime.totalMemory();
    final long totalMemory = (_talMemory / (1024 * 1024));
    long _freeMemory = runtime.freeMemory();
    final long freeMemory = (_freeMemory / (1024 * 1024));
    final long usedMemory = (totalMemory - freeMemory);
    Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
    _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER.info(("[AgentA] Goal count: " + Integer.valueOf(this.totalTasks)));
    Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_1 = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
    _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_1.info((("Total execution time: " + Long.valueOf(executionTime)) + " ms"));
    Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_2 = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
    _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_2.info("Memory Usage:");
    Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_3 = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
    _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_3.info((("  Total Memory: " + Long.valueOf(totalMemory)) + " MB"));
    Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_4 = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
    _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_4.info((("  Free Memory: " + Long.valueOf(freeMemory)) + " MB"));
    Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_5 = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
    _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER_5.info((("  Used Memory: " + Long.valueOf(usedMemory)) + " MB"));
    this.scheduler.shutdown();
  }

  protected ScheduledFuture<Object> printEvenNumbers(final int current, final int limit) {
    ScheduledFuture<Object> _xifexpression = null;
    if ((current <= limit)) {
      ScheduledFuture<Object> _xblockexpression = null;
      {
        Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
        String _string = Integer.valueOf(current).toString();
        _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER.info(("[AgentA] " + _string));
        final Callable<Object> _function = () -> {
          return this.printEvenNumbers((current + 2), limit);
        };
        _xblockexpression = this.scheduler.<Object>schedule(_function, 1000, TimeUnit.MILLISECONDS);
      }
      _xifexpression = _xblockexpression;
    }
    return _xifexpression;
  }

  protected ScheduledFuture<Object> printTable(final int m, final int n, final int limit) {
    ScheduledFuture<Object> _xifexpression = null;
    if ((n <= limit)) {
      ScheduledFuture<Object> _xblockexpression = null;
      {
        Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
        _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER.info(((((("[AgentA] " + Integer.valueOf(m)) + " x ") + Integer.valueOf(n)) + " = ") + Integer.valueOf((m * n))));
        final Callable<Object> _function = () -> {
          return this.printTable(m, (n + 1), limit);
        };
        _xblockexpression = this.scheduler.<Object>schedule(_function, 1000, TimeUnit.MILLISECONDS);
      }
      _xifexpression = _xblockexpression;
    }
    return _xifexpression;
  }

  protected ScheduledFuture<Object> printNumbers(final int current, final int limit) {
    ScheduledFuture<Object> _xifexpression = null;
    if ((current <= limit)) {
      ScheduledFuture<Object> _xblockexpression = null;
      {
        Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
        String _string = Integer.valueOf(current).toString();
        _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER.info(("[AgentA] " + _string));
        final Callable<Object> _function = () -> {
          return this.printNumbers((current + 1), limit);
        };
        _xblockexpression = this.scheduler.<Object>schedule(_function, 1000, TimeUnit.MILLISECONDS);
      }
      _xifexpression = _xblockexpression;
    }
    return _xifexpression;
  }

  protected ScheduledFuture<Object> arithmeticOperations(final int n) {
    ScheduledFuture<Object> _xifexpression = null;
    if ((n <= 50)) {
      ScheduledFuture<Object> _xblockexpression = null;
      {
        final int addition = (n + n);
        final int multiplication = (n * n);
        final int subtraction = (n - n);
        String _xifexpression_1 = null;
        if ((n != 0)) {
          _xifexpression_1 = Integer.valueOf((n / n)).toString();
        } else {
          _xifexpression_1 = "undefined";
        }
        final String division = _xifexpression_1;
        Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
        _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER.info(((((((((("[AgentA] For " + Integer.valueOf(n)) + ": Addition=") + Integer.valueOf(addition)) + ", Multiplication=") + Integer.valueOf(multiplication)) + 
          ", Subtraction=") + Integer.valueOf(subtraction)) + ", Division=") + division));
        final Callable<Object> _function = () -> {
          return this.arithmeticOperations((n + 1));
        };
        _xblockexpression = this.scheduler.<Object>schedule(_function, 1000, TimeUnit.MILLISECONDS);
      }
      _xifexpression = _xblockexpression;
    }
    return _xifexpression;
  }

  private void $behaviorUnit$Destroy$1(final Destroy occurrence) {
    Logging _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER = this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER();
    _$CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER.info("[AgentA] Stopping MAS");
    this.scheduler.shutdown();
  }

  @Extension
  @ImportedCapacityFeature(DefaultContextInteractions.class)
  @SyntheticMember
  private transient AtomicSkillReference $CAPACITY_USE$IO_SARL_API_CORE_DEFAULTCONTEXTINTERACTIONS;

  @SyntheticMember
  @Pure
  private DefaultContextInteractions $CAPACITY_USE$IO_SARL_API_CORE_DEFAULTCONTEXTINTERACTIONS$CALLER() {
    if (this.$CAPACITY_USE$IO_SARL_API_CORE_DEFAULTCONTEXTINTERACTIONS == null || this.$CAPACITY_USE$IO_SARL_API_CORE_DEFAULTCONTEXTINTERACTIONS.get() == null) {
      this.$CAPACITY_USE$IO_SARL_API_CORE_DEFAULTCONTEXTINTERACTIONS = $getSkill(DefaultContextInteractions.class);
    }
    return $castSkill(DefaultContextInteractions.class, this.$CAPACITY_USE$IO_SARL_API_CORE_DEFAULTCONTEXTINTERACTIONS);
  }

  @Extension
  @ImportedCapacityFeature(Logging.class)
  @SyntheticMember
  private transient AtomicSkillReference $CAPACITY_USE$IO_SARL_API_CORE_LOGGING;

  @SyntheticMember
  @Pure
  private Logging $CAPACITY_USE$IO_SARL_API_CORE_LOGGING$CALLER() {
    if (this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING == null || this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING.get() == null) {
      this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING = $getSkill(Logging.class);
    }
    return $castSkill(Logging.class, this.$CAPACITY_USE$IO_SARL_API_CORE_LOGGING);
  }

  @SyntheticMember
  @PerceptGuardEvaluator
  private void $guardEvaluator$Initialize(final Initialize occurrence, final Collection<Runnable> ___SARLlocal_runnableCollection) {
    assert occurrence != null;
    assert ___SARLlocal_runnableCollection != null;
    ___SARLlocal_runnableCollection.add(() -> $behaviorUnit$Initialize$0(occurrence));
  }

  @SyntheticMember
  @PerceptGuardEvaluator
  private void $guardEvaluator$Destroy(final Destroy occurrence, final Collection<Runnable> ___SARLlocal_runnableCollection) {
    assert occurrence != null;
    assert ___SARLlocal_runnableCollection != null;
    ___SARLlocal_runnableCollection.add(() -> $behaviorUnit$Destroy$1(occurrence));
  }

  @SyntheticMember
  @Override
  public void $getSupportedEvents(final Set<Class<? extends Event>> toBeFilled) {
    super.$getSupportedEvents(toBeFilled);
    toBeFilled.add(Destroy.class);
    toBeFilled.add(Initialize.class);
  }

  @SyntheticMember
  @Override
  public boolean $isSupportedEvent(final Class<? extends Event> event) {
    if (Destroy.class.isAssignableFrom(event)) {
      return true;
    }
    if (Initialize.class.isAssignableFrom(event)) {
      return true;
    }
    return false;
  }

  @SyntheticMember
  @Override
  public void $evaluateBehaviorGuards(final Object event, final Collection<Runnable> callbacks) {
    super.$evaluateBehaviorGuards(event, callbacks);
    if (event instanceof Destroy) {
      final Destroy occurrence = (Destroy) event;
      $guardEvaluator$Destroy(occurrence, callbacks);
    }
    if (event instanceof Initialize) {
      final Initialize occurrence = (Initialize) event;
      $guardEvaluator$Initialize(occurrence, callbacks);
    }
  }

  @Override
  @Pure
  @SyntheticMember
  public boolean equals(final Object obj) {
    if (this == obj)
      return true;
    if (obj == null)
      return false;
    if (getClass() != obj.getClass())
      return false;
    agentA other = (agentA) obj;
    if (other.currentTaskId != this.currentTaskId)
      return false;
    if (other.startTime == null) {
      if (this.startTime != null)
        return false;
    } else if (this.startTime == null)
      return false;
    if (other.startTime != null && other.startTime.longValue() != this.startTime.longValue())
      return false;
    if (other.totalTasks != this.totalTasks)
      return false;
    if (other.completedTasks != this.completedTasks)
      return false;
    return super.equals(obj);
  }

  @Override
  @Pure
  @SyntheticMember
  public int hashCode() {
    int result = super.hashCode();
    final int prime = 31;
    result = prime * result + Integer.hashCode(this.currentTaskId);
    result = prime * result + Objects.hashCode(this.startTime);
    result = prime * result + Integer.hashCode(this.totalTasks);
    result = prime * result + Integer.hashCode(this.completedTasks);
    return result;
  }

  @SyntheticMember
  public agentA(final UUID parentID, final UUID agentID) {
    super(parentID, agentID);
  }

  @SyntheticMember
  @Inject
  public agentA(final UUID parentID, final UUID agentID, final DynamicSkillProvider skillProvider) {
    super(parentID, agentID, skillProvider);
  }
}
