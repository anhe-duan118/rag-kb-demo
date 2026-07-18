<template>
  <el-container class="app-shell">
    <el-aside class="side-nav" width="260px">
      <section class="brand-block">
        <h1>劳动合同法律助手</h1>
        <p>RAG 知识库实训项目</p>
      </section>

      <el-menu class="nav-menu" :default-active="activePage" @select="activePage = $event">
        <el-menu-item index="chat">
          <el-icon><ChatLineRound /></el-icon>
          <span>AI 问答</span>
        </el-menu-item>
        <el-menu-item index="review">
          <el-icon><DocumentChecked /></el-icon>
          <span>合同审查</span>
        </el-menu-item>
        <el-menu-item index="docs">
          <el-icon><Files /></el-icon>
          <span>知识文档</span>
        </el-menu-item>
      </el-menu>

      <section class="notice-block">
        <strong>演示边界</strong>
        <p>本系统提供劳动合同法律信息辅助，不替代律师、仲裁机构或法院意见。</p>
      </section>
    </el-aside>

    <el-container>
      <el-header class="top-bar">
        <div>
          <p class="eyebrow">Modern Institutional</p>
          <h2>{{ currentPage.title }}</h2>
        </div>
        <el-tag :type="healthOk ? 'success' : 'danger'" effect="light" round>
          {{ healthText }}
        </el-tag>
      </el-header>

      <el-main class="main-canvas">
        <section v-if="activePage === 'chat'" class="page-grid">
          <div class="primary-panel">
            <p class="section-label">AI 问答</p>
            <h3>把劳动合同问题说清楚</h3>
            <p class="muted">输入自然语言问题，系统后续会返回结论摘要、法律依据、维权流程、证据清单和注意事项。</p>
            <el-input
              v-model="question"
              type="textarea"
              :rows="6"
              placeholder="例如：入职两个月还没签劳动合同，我可以要求赔偿吗？"
            />
            <div class="panel-actions">
              <el-button type="primary" :icon="Promotion">发送咨询</el-button>
              <el-button :icon="Refresh" @click="question = ''">清空</el-button>
            </div>
          </div>

          <div class="support-panel">
            <h4>高频问题</h4>
            <button v-for="item in quickQuestions" :key="item" class="quick-item" @click="question = item">
              {{ item }}
            </button>
          </div>
        </section>

        <section v-if="activePage === 'review'" class="page-grid">
          <div class="primary-panel">
            <p class="section-label">合同审查</p>
            <h3>检查条款中的常见风险</h3>
            <p class="muted">先准备条款粘贴区和风险结果占位，后续可接后端合同审查接口。</p>
            <el-input
              v-model="contractText"
              type="textarea"
              :rows="10"
              placeholder="在此粘贴劳动合同条款，例如试用期、加班费、解除条件、竞业限制等内容。"
            />
            <div class="panel-actions">
              <el-button type="primary" :icon="Search">开始审查</el-button>
              <el-button :icon="Delete" @click="contractText = ''">清空</el-button>
            </div>
          </div>

          <div class="support-panel risk-list">
            <h4>风险结果预览</h4>
            <article class="risk-card high">
              <span>高风险</span>
              <strong>试用期约定异常</strong>
              <p>试用期期限或工资标准可能需要核对法定要求。</p>
            </article>
            <article class="risk-card medium">
              <span>中风险</span>
              <strong>加班费表述模糊</strong>
              <p>建议明确工时制度、审批方式和计算规则。</p>
            </article>
          </div>
        </section>

        <section v-if="activePage === 'docs'" class="docs-page">
          <div class="primary-panel">
            <p class="section-label">知识文档</p>
            <h3>维护小而准的法规政策知识库</h3>
            <p class="muted">首版展示文档入库结构，后续接解析、切分、向量化和版本管理。</p>
            <el-table :data="documents" class="doc-table">
              <el-table-column prop="title" label="文档名称" min-width="180" />
              <el-table-column prop="source" label="来源" width="160" />
              <el-table-column prop="status" label="状态" width="120">
                <template #default="{ row }">
                  <el-tag size="small" type="success">{{ row.status }}</el-tag>
                </template>
              </el-table-column>
            </el-table>
          </div>
        </section>
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import { computed, onMounted, ref } from 'vue'
import { Delete, Promotion, Refresh, Search } from '@element-plus/icons-vue'
import { getHealth } from './api/http'

const activePage = ref('chat')
const question = ref('')
const contractText = ref('')
const healthOk = ref(false)
const healthText = ref('后端服务未连接')

const pages = {
  chat: { title: 'AI 问答' },
  review: { title: '合同审查' },
  docs: { title: '知识文档' }
}

const currentPage = computed(() => pages[activePage.value])

const quickQuestions = [
  '公司要求加班但是不给加班费怎么办？',
  '入职两个月还没签劳动合同，我能要求赔偿吗？',
  '试用期被公司无理由辞退怎么办？',
  '离职后工资一直不发怎么办？'
]

const documents = [
  { title: '中华人民共和国劳动合同法', source: '国家法律法规数据库', status: '已启用' },
  { title: '劳动争议司法解释示例', source: '最高人民法院', status: '已启用' },
  { title: '工资支付政策 FAQ', source: '项目自建', status: '已启用' }
]

async function refreshHealth() {
  try {
    const response = await getHealth()
    healthOk.value = response.data?.status === 'ok'
    healthText.value = healthOk.value ? '后端服务已连接' : '后端服务未连接'
  } catch {
    healthOk.value = false
    healthText.value = '后端服务未连接'
  }
}

onMounted(refreshHealth)
</script>
