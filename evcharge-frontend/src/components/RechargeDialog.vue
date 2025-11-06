<template>
  <el-dialog
    v-model="visible"
    title="账户充值"
    width="480px"
    @close="handleClose"
  >
    <div class="recharge-content">
      <div class="amount-input">
        <el-input
          v-model.number="amount"
          type="number"
          size="large"
          placeholder="请输入充值金额"
        >
          <template #prefix>¥</template>
        </el-input>
      </div>

      <div class="quick-amounts">
        <div class="quick-title">快捷金额</div>
        <div class="amount-buttons">
          <el-button
            v-for="quickAmount in quickAmounts"
            :key="quickAmount"
            :type="amount === quickAmount ? 'primary' : 'default'"
            @click="amount = quickAmount"
          >
            ¥{{ quickAmount }}
          </el-button>
        </div>
      </div>

      <div class="payment-method">
        <div class="method-title">支付方式</div>
        <el-radio-group v-model="paymentMethod" class="method-options">
          <el-radio value="wechat">
            <el-icon><Promotion /></el-icon>
            微信支付
          </el-radio>
          <el-radio value="alipay">
            <el-icon><Money /></el-icon>
            支付宝
          </el-radio>
        </el-radio-group>
      </div>

      <div class="recharge-tips">
        <el-alert type="info" :closable="false">
          <template #title>温馨提示</template>
          <ul>
            <li>充值金额最低10元，最高1000元</li>
            <li>充值后立即到账</li>
            <li>充值金额不可提现，请合理充值</li>
          </ul>
        </el-alert>
      </div>
    </div>

    <template #footer>
      <el-button @click="handleClose">取消</el-button>
      <el-button type="primary" @click="handleConfirm" :loading="loading">
        确认充值
      </el-button>
    </template>
  </el-dialog>
</template>

<script setup>
import { ref, watch } from 'vue'

const props = defineProps({
  modelValue: {
    type: Boolean,
    default: false
  }
})

const emit = defineEmits(['update:modelValue', 'confirm'])

const visible = ref(props.modelValue)
const amount = ref(50)
const paymentMethod = ref('wechat')
const loading = ref(false)

const quickAmounts = [20, 50, 100, 200, 500]

watch(() => props.modelValue, (val) => {
  visible.value = val
})

watch(visible, (val) => {
  emit('update:modelValue', val)
})

const handleClose = () => {
  visible.value = false
  amount.value = 50
  paymentMethod.value = 'wechat'
}

const handleConfirm = async () => {
  if (!amount.value || amount.value < 10) {
    ElMessage.warning('充值金额最低10元')
    return
  }
  if (amount.value > 1000) {
    ElMessage.warning('单次充值金额最高1000元')
    return
  }

  loading.value = true
  emit('confirm', { amount: amount.value, paymentMethod: paymentMethod.value })

  // 模拟支付延迟
  setTimeout(() => {
    loading.value = false
    handleClose()
  }, 1000)
}
</script>

<style scoped lang="scss">
.recharge-content {
  .amount-input {
    margin-bottom: 24px;

    :deep(.el-input__inner) {
      font-size: 24px;
      font-weight: 600;
      text-align: center;
    }
  }

  .quick-amounts {
    margin-bottom: 24px;

    .quick-title {
      font-size: 14px;
      color: var(--text-secondary);
      margin-bottom: 12px;
    }

    .amount-buttons {
      display: grid;
      grid-template-columns: repeat(3, 1fr);
      gap: 12px;
    }
  }

  .payment-method {
    margin-bottom: 24px;

    .method-title {
      font-size: 14px;
      color: var(--text-secondary);
      margin-bottom: 12px;
    }

    .method-options {
      width: 100%;

      :deep(.el-radio) {
        width: 100%;
        padding: 16px;
        margin-right: 0;
        margin-bottom: 12px;
        border: 1px solid var(--border-color);
        border-radius: var(--radius-sm);
        transition: all 0.3s ease;

        &:hover {
          border-color: var(--primary-color);
        }

        .el-icon {
          margin-right: 8px;
        }
      }

      :deep(.el-radio__input.is-checked + .el-radio__label) {
        color: var(--primary-color);
      }
    }
  }

  .recharge-tips {
    :deep(.el-alert) {
      background: var(--bg-secondary);

      ul {
        margin: 8px 0 0 0;
        padding-left: 20px;

        li {
          margin-bottom: 4px;
          font-size: 12px;
          color: var(--text-secondary);
        }
      }
    }
  }
}
</style>
