/*
 * Licensed to the Apache Software Foundation (ASF) under one or more
 * contributor license agreements.  See the NOTICE file distributed with
 * this work for additional information regarding copyright ownership.
 * The ASF licenses this file to You under the Apache License, Version 2.0
 * (the "License"); you may not use this file except in compliance with
 * the License.  You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.apache.shardingsphere.encrypt.yaml.swapper.rule;

import org.apache.shardingsphere.encrypt.config.rule.EncryptColumnItemRuleConfiguration;
import org.apache.shardingsphere.encrypt.config.rule.EncryptColumnRuleConfiguration;
import org.apache.shardingsphere.encrypt.yaml.config.rule.YamlEncryptColumnItemRuleConfiguration;
import org.apache.shardingsphere.encrypt.yaml.config.rule.YamlEncryptColumnRuleConfiguration;
import org.junit.jupiter.api.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class YamlEncryptColumnRuleConfigurationSwapperTest {
    
    private final YamlEncryptColumnRuleConfigurationSwapper swapper = new YamlEncryptColumnRuleConfigurationSwapper();
    
    @Test
    void assertSwapToYamlConfigurationWithoutOptionalColumns() {
        EncryptColumnRuleConfiguration data = new EncryptColumnRuleConfiguration("col", new EncryptColumnItemRuleConfiguration("cipher_col", "aes_encryptor"));
        YamlEncryptColumnRuleConfiguration actual = swapper.swapToYamlConfiguration(data);
        assertThat(actual.getName(), is("col"));
        assertThat(actual.getCipher().getName(), is("cipher_col"));
        assertThat(actual.getCipher().getEncryptorName(), is("aes_encryptor"));
        assertNull(actual.getAssistedQuery());
        assertNull(actual.getLikeQuery());
    }
    
    @Test
    void assertSwapToYamlConfigurationWithAssistedQuery() {
        EncryptColumnRuleConfiguration data = new EncryptColumnRuleConfiguration("col", new EncryptColumnItemRuleConfiguration("cipher_col", "aes_encryptor"));
        data.setAssistedQuery(new EncryptColumnItemRuleConfiguration("assisted_col", "assisted_encryptor"));
        YamlEncryptColumnRuleConfiguration actual = swapper.swapToYamlConfiguration(data);
        assertThat(actual.getName(), is("col"));
        assertNotNull(actual.getAssistedQuery());
        assertThat(actual.getAssistedQuery().getName(), is("assisted_col"));
        assertThat(actual.getAssistedQuery().getEncryptorName(), is("assisted_encryptor"));
    }
    
    @Test
    void assertSwapToYamlConfigurationWithLikeQuery() {
        EncryptColumnRuleConfiguration data = new EncryptColumnRuleConfiguration("col", new EncryptColumnItemRuleConfiguration("cipher_col", "aes_encryptor"));
        data.setLikeQuery(new EncryptColumnItemRuleConfiguration("like_col", "like_encryptor"));
        YamlEncryptColumnRuleConfiguration actual = swapper.swapToYamlConfiguration(data);
        assertThat(actual.getName(), is("col"));
        assertNotNull(actual.getLikeQuery());
        assertThat(actual.getLikeQuery().getName(), is("like_col"));
        assertThat(actual.getLikeQuery().getEncryptorName(), is("like_encryptor"));
    }
    
    @Test
    void assertSwapToYamlConfigurationWithAllOptionalColumns() {
        EncryptColumnRuleConfiguration data = new EncryptColumnRuleConfiguration("col", new EncryptColumnItemRuleConfiguration("cipher_col", "aes_encryptor"));
        data.setAssistedQuery(new EncryptColumnItemRuleConfiguration("assisted_col", "assisted_encryptor"));
        data.setLikeQuery(new EncryptColumnItemRuleConfiguration("like_col", "like_encryptor"));
        YamlEncryptColumnRuleConfiguration actual = swapper.swapToYamlConfiguration(data);
        assertThat(actual.getName(), is("col"));
        assertNotNull(actual.getCipher());
        assertNotNull(actual.getAssistedQuery());
        assertNotNull(actual.getLikeQuery());
    }
    
    @Test
    void assertSwapToObjectWithoutOptionalColumns() {
        YamlEncryptColumnRuleConfiguration yamlConfig = new YamlEncryptColumnRuleConfiguration();
        yamlConfig.setName("col");
        YamlEncryptColumnItemRuleConfiguration cipherConfig = new YamlEncryptColumnItemRuleConfiguration();
        cipherConfig.setName("cipher_col");
        cipherConfig.setEncryptorName("aes_encryptor");
        yamlConfig.setCipher(cipherConfig);
        EncryptColumnRuleConfiguration actual = swapper.swapToObject(yamlConfig);
        assertThat(actual.getName(), is("col"));
        assertThat(actual.getCipher().getName(), is("cipher_col"));
        assertThat(actual.getCipher().getEncryptorName(), is("aes_encryptor"));
        assertFalse(actual.getAssistedQuery().isPresent());
        assertFalse(actual.getLikeQuery().isPresent());
    }
    
    @Test
    void assertSwapToObjectWithAssistedQuery() {
        YamlEncryptColumnRuleConfiguration yamlConfig = new YamlEncryptColumnRuleConfiguration();
        yamlConfig.setName("col");
        YamlEncryptColumnItemRuleConfiguration cipherConfig = new YamlEncryptColumnItemRuleConfiguration();
        cipherConfig.setName("cipher_col");
        cipherConfig.setEncryptorName("aes_encryptor");
        yamlConfig.setCipher(cipherConfig);
        YamlEncryptColumnItemRuleConfiguration assistedConfig = new YamlEncryptColumnItemRuleConfiguration();
        assistedConfig.setName("assisted_col");
        assistedConfig.setEncryptorName("assisted_encryptor");
        yamlConfig.setAssistedQuery(assistedConfig);
        EncryptColumnRuleConfiguration actual = swapper.swapToObject(yamlConfig);
        assertTrue(actual.getAssistedQuery().isPresent());
        assertThat(actual.getAssistedQuery().get().getName(), is("assisted_col"));
        assertThat(actual.getAssistedQuery().get().getEncryptorName(), is("assisted_encryptor"));
    }
    
    @Test
    void assertSwapToObjectWithLikeQuery() {
        YamlEncryptColumnRuleConfiguration yamlConfig = new YamlEncryptColumnRuleConfiguration();
        yamlConfig.setName("col");
        YamlEncryptColumnItemRuleConfiguration cipherConfig = new YamlEncryptColumnItemRuleConfiguration();
        cipherConfig.setName("cipher_col");
        cipherConfig.setEncryptorName("aes_encryptor");
        yamlConfig.setCipher(cipherConfig);
        YamlEncryptColumnItemRuleConfiguration likeConfig = new YamlEncryptColumnItemRuleConfiguration();
        likeConfig.setName("like_col");
        likeConfig.setEncryptorName("like_encryptor");
        yamlConfig.setLikeQuery(likeConfig);
        EncryptColumnRuleConfiguration actual = swapper.swapToObject(yamlConfig);
        assertTrue(actual.getLikeQuery().isPresent());
        assertThat(actual.getLikeQuery().get().getName(), is("like_col"));
        assertThat(actual.getLikeQuery().get().getEncryptorName(), is("like_encryptor"));
    }
}
